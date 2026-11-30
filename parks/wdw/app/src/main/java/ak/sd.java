package ak;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class sd implements Window.Callback {

    @JvmField
    @NotNull
    public static final c c = new c();

    @NotNull
    public static final a d = new a();

    @NotNull
    public static final WeakHashMap e = new WeakHashMap();

    @NotNull
    public static List<? extends WeakReference<h7>> f = CollectionsKt.emptyList();

    @NotNull
    public final Window.Callback a;
    public boolean b;

    public static final class a implements Window.Callback {
        @Override // android.view.Window.Callback
        public final boolean dispatchGenericMotionEvent(@NotNull MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyEvent(@NotNull KeyEvent keyEvent) {
            Intrinsics.checkNotNullParameter(keyEvent, "event");
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyShortcutEvent(@NotNull KeyEvent keyEvent) {
            Intrinsics.checkNotNullParameter(keyEvent, "event");
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchPopulateAccessibilityEvent(@NotNull AccessibilityEvent accessibilityEvent) {
            Intrinsics.checkNotNullParameter(accessibilityEvent, "event");
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchTouchEvent(@NotNull MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchTrackballEvent(@NotNull MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            return false;
        }

        @Override // android.view.Window.Callback
        public final void onActionModeFinished(@NotNull ActionMode actionMode) {
            Intrinsics.checkNotNullParameter(actionMode, "mode");
        }

        @Override // android.view.Window.Callback
        public final void onActionModeStarted(@NotNull ActionMode actionMode) {
            Intrinsics.checkNotNullParameter(actionMode, "mode");
        }

        @Override // android.view.Window.Callback
        public final void onAttachedToWindow() {
        }

        @Override // android.view.Window.Callback
        public final void onContentChanged() {
        }

        @Override // android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i, @NotNull Menu menu) {
            Intrinsics.checkNotNullParameter(menu, "menu");
            return false;
        }

        @Override // android.view.Window.Callback
        @Nullable
        public final View onCreatePanelView(int i) {
            return null;
        }

        @Override // android.view.Window.Callback
        public final void onDetachedFromWindow() {
        }

        @Override // android.view.Window.Callback
        public final boolean onMenuItemSelected(int i, @NotNull MenuItem menuItem) {
            Intrinsics.checkNotNullParameter(menuItem, "item");
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean onMenuOpened(int i, @NotNull Menu menu) {
            Intrinsics.checkNotNullParameter(menu, "menu");
            return false;
        }

        @Override // android.view.Window.Callback
        public final void onPanelClosed(int i, @NotNull Menu menu) {
            Intrinsics.checkNotNullParameter(menu, "menu");
        }

        @Override // android.view.Window.Callback
        public final boolean onPreparePanel(int i, @Nullable View view, @NotNull Menu menu) {
            Intrinsics.checkNotNullParameter(menu, "menu");
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean onSearchRequested(@NotNull SearchEvent searchEvent) {
            Intrinsics.checkNotNullParameter(searchEvent, "searchEvent");
            return false;
        }

        @Override // android.view.Window.Callback
        public final void onWindowAttributesChanged(@NotNull WindowManager.LayoutParams layoutParams) {
            Intrinsics.checkNotNullParameter(layoutParams, "attrs");
        }

        @Override // android.view.Window.Callback
        public final void onWindowFocusChanged(boolean z) {
        }

        @Override // android.view.Window.Callback
        @Nullable
        public final ActionMode onWindowStartingActionMode(@NotNull ActionMode.Callback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            return null;
        }

        @Override // android.view.Window.Callback
        public final boolean onSearchRequested() {
            return false;
        }

        @Override // android.view.Window.Callback
        @Nullable
        public final ActionMode onWindowStartingActionMode(@NotNull ActionMode.Callback callback, int i) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            return null;
        }
    }

    public static final class b {
        public static void a(@NotNull Window window) {
            c cVar = sd.c;
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(cVar, "staticProvider");
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(cVar, "staticProvider");
            if (window.getCallback() instanceof sd) {
                return;
            }
            Iterator it = sd.e.keySet().iterator();
            while (it.hasNext()) {
                ((sd) it.next()).b = false;
            }
            sd sdVar = new sd(window.getCallback());
            WeakHashMap weakHashMap = sd.e;
            Boolean bool = Boolean.TRUE;
            Intrinsics.checkNotNullExpressionValue(bool, "TRUE");
            weakHashMap.put(sdVar, bool);
            window.setCallback(sdVar);
        }
    }

    public static final class c {
    }

    public sd(@Nullable Window.Callback callback) {
        Intrinsics.checkNotNullParameter(c, "staticProvider");
        this.a = callback == null ? d : callback;
        this.b = true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(@NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        return this.a.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(@NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        return this.a.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(@NotNull AccessibilityEvent accessibilityEvent) {
        Intrinsics.checkNotNullParameter(accessibilityEvent, "event");
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        if (this.b) {
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            uh.j.i(motionEvent);
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            Iterator<? extends WeakReference<h7>> it = f.iterator();
            while (it.hasNext()) {
                h7 h7Var = it.next().get();
                if (h7Var != null) {
                    h7Var.a(motionEvent);
                }
            }
        }
        return this.a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "event");
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(@NotNull ActionMode actionMode) {
        Intrinsics.checkNotNullParameter(actionMode, "mode");
        this.a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(@NotNull ActionMode actionMode) {
        Intrinsics.checkNotNullParameter(actionMode, "mode");
        this.a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        this.a.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return this.a.onCreatePanelMenu(i, menu);
    }

    @Override // android.view.Window.Callback
    @Nullable
    public final View onCreatePanelView(int i) {
        return this.a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, @NotNull MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "item");
        return this.a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return this.a.onMenuOpened(i, menu);
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.a.onPanelClosed(i, menu);
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        this.a.onPointerCaptureChanged(z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, @Nullable View view, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return this.a.onPreparePanel(i, view, menu);
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(@NotNull List<KeyboardShortcutGroup> list, @Nullable Menu menu, int i) {
        Intrinsics.checkNotNullParameter(list, "data");
        this.a.onProvideKeyboardShortcuts(list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(@NotNull SearchEvent searchEvent) {
        Intrinsics.checkNotNullParameter(searchEvent, "searchEvent");
        return this.a.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(@NotNull WindowManager.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "attrs");
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    @Nullable
    public final ActionMode onWindowStartingActionMode(@NotNull ActionMode.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.a.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    @Nullable
    public final ActionMode onWindowStartingActionMode(@NotNull ActionMode.Callback callback, int i) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.a.onWindowStartingActionMode(callback, i);
    }
}
