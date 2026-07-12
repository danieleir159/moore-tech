const loadedUsers = new Set();

function showAlert(message) {
  document.getElementById('alert-container').innerHTML =
    `<div class="alert alert-danger alert-dismissible fade show" role="alert">
       ${message}
       <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
     </div>`;
}

function renderPosts(container, posts) {
  if (posts.length === 0) {
    container.innerHTML = '<p class="text-muted">No posts found.</p>';
    return;
  }
  container.innerHTML = posts.map(post =>
    `<div class="card mb-2">
       <div class="card-body py-2">
         <h6 class="card-title mb-1">${escapeHtml(post.title)}</h6>
         <p class="card-text small text-muted mb-0">${escapeHtml(post.body)}</p>
       </div>
     </div>`).join('');
}

function escapeHtml(text) {
  const div = document.createElement('div');
  div.textContent = text;
  return div.innerHTML;
}

async function loadPosts(userId) {
  const container = document.querySelector(`.posts-container[data-user-id="${userId}"]`);
  try {
    const response = await fetch(`/api/users/${userId}/posts`);
    if (!response.ok) {
      const err = await response.json().catch(() => ({}));
      throw new Error(err.error || 'Failed to load posts.');
    }
    renderPosts(container, await response.json());
    loadedUsers.add(userId);
  } catch (e) {
    container.innerHTML = '<p class="text-danger">Could not load posts.</p>';
    showAlert(e.message);
  }
}

document.querySelectorAll('.user-toggle').forEach(button => {
  button.addEventListener('click', () => {
    const userId = button.dataset.userId;
    if (!loadedUsers.has(userId)) {
      loadPosts(userId);
    }
  });
});

document.getElementById('refresh-btn').addEventListener('click', async () => {
  const btn = document.getElementById('refresh-btn');
  btn.disabled = true;
  btn.textContent = 'Refreshing…';
  try {
    const response = await fetch('/api/refresh', { method: 'POST' });
    if (!response.ok) {
      const err = await response.json().catch(() => ({}));
      throw new Error(err.error || 'Refresh failed.');
    }
    window.location.reload();
  } catch (e) {
    showAlert(e.message);
    btn.disabled = false;
    btn.textContent = 'Refresh data';
  }
});
