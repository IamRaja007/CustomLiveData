# MyLiveData – A Custom LiveData Implementation

This project is a **from-scratch implementation of LiveData**, designed to help you understand how LiveData really works under the hood.  
It’s not a full replacement for Android’s official LiveData, but a learning project that demonstrates the core ideas behind it.

---

## ✨ Features
- Store and deliver data updates to observers.
- Lifecycle-aware: observers only receive updates when their `LifecycleOwner` is active (e.g., `STARTED` or `RESUMED`).
- Supports both:
    - **`setValue`** → synchronous updates.
    - **`postValue`** → asynchronous updates on the main thread.
- Observers are automatically cleaned up when their `LifecycleOwner` is destroyed.

**Note:** It isn't as feature-packed as the official one (no versioning, no threading edge cases), but it gives an insight into the fundamentals: data storage, lifecycle awareness, observer management, and leak-free cleanup.
