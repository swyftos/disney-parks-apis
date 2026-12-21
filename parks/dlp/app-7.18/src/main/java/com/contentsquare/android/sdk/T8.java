package com.contentsquare.android.sdk;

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
import androidx.annotation.RequiresApi;
import androidx.media3.ui.DefaultTimeBar;
import androidx.work.impl.WorkManagerImpl;
import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.Contentsquare;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class T8 implements Window.Callback {

    @JvmField
    @NotNull
    public static final c d = new c();

    @NotNull
    public static final a e = new a();

    @NotNull
    public static final WeakHashMap f = new WeakHashMap();

    @NotNull
    public static List<? extends WeakReference<InterfaceC0364y3>> g = CollectionsKt.emptyList();

    @NotNull
    public final c a;

    @NotNull
    public final Window.Callback b;
    public boolean c;

    public static final class a implements Window.Callback {
        @Override // android.view.Window.Callback
        public final boolean dispatchGenericMotionEvent(@NotNull MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyEvent(@NotNull KeyEvent keyEvent) {
            Intrinsics.checkNotNullParameter(keyEvent, DatabaseConstants.EVENT_FIELD);
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchKeyShortcutEvent(@NotNull KeyEvent keyEvent) {
            Intrinsics.checkNotNullParameter(keyEvent, DatabaseConstants.EVENT_FIELD);
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchPopulateAccessibilityEvent(@NotNull AccessibilityEvent accessibilityEvent) {
            Intrinsics.checkNotNullParameter(accessibilityEvent, DatabaseConstants.EVENT_FIELD);
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchTouchEvent(@NotNull MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
            return false;
        }

        @Override // android.view.Window.Callback
        public final boolean dispatchTrackballEvent(@NotNull MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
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
        public final boolean onSearchRequested() {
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
        public final boolean onSearchRequested(@NotNull SearchEvent searchEvent) {
            Intrinsics.checkNotNullParameter(searchEvent, "searchEvent");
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
            c cVar = T8.d;
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(cVar, "staticProvider");
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(cVar, "staticProvider");
            if (window.getCallback() instanceof T8) {
                return;
            }
            Iterator it = T8.f.keySet().iterator();
            while (it.hasNext()) {
                ((T8) it.next()).c = false;
            }
            T8 t8 = new T8(window.getCallback());
            WeakHashMap weakHashMap = T8.f;
            Boolean bool = Boolean.TRUE;
            Intrinsics.checkNotNullExpressionValue(bool, "TRUE");
            weakHashMap.put(t8, bool);
            window.setCallback(t8);
        }
    }

    public static final class c {
    }

    public T8(@Nullable Window.Callback callback) {
        c cVar = d;
        Intrinsics.checkNotNullParameter(cVar, "staticProvider");
        this.a = cVar;
        this.b = callback == null ? e : callback;
        this.c = true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
        return this.b.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(@NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, DatabaseConstants.EVENT_FIELD);
        return this.b.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(@NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, DatabaseConstants.EVENT_FIELD);
        return this.b.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(@NotNull AccessibilityEvent accessibilityEvent) {
        Intrinsics.checkNotNullParameter(accessibilityEvent, DatabaseConstants.EVENT_FIELD);
        return this.b.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
        if (this.c) {
            this.a.getClass();
            Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
            Contentsquare.consumeEvent(motionEvent);
            this.a.getClass();
            Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
            Iterator<? extends WeakReference<InterfaceC0364y3>> it = g.iterator();
            while (it.hasNext()) {
                InterfaceC0364y3 interfaceC0364y3 = it.next().get();
                if (interfaceC0364y3 != null) {
                    interfaceC0364y3.a(motionEvent);
                }
            }
        }
        return this.b.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, DatabaseConstants.EVENT_FIELD);
        return this.b.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(@NotNull ActionMode actionMode) {
        Intrinsics.checkNotNullParameter(actionMode, "mode");
        this.b.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(@NotNull ActionMode actionMode) {
        Intrinsics.checkNotNullParameter(actionMode, "mode");
        this.b.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.b.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        this.b.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return this.b.onCreatePanelMenu(i, menu);
    }

    @Override // android.view.Window.Callback
    @Nullable
    public final View onCreatePanelView(int i) {
        return this.b.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.b.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, @NotNull MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "item");
        return this.b.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return this.b.onMenuOpened(i, menu);
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.b.onPanelClosed(i, menu);
    }

    @Override // android.view.Window.Callback
    @RequiresApi(api = DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP)
    public final void onPointerCaptureChanged(boolean z) {
        this.b.onPointerCaptureChanged(z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, @Nullable View view, @NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return this.b.onPreparePanel(i, view, menu);
    }

    @Override // android.view.Window.Callback
    @RequiresApi(api = 24)
    public final void onProvideKeyboardShortcuts(@NotNull List<KeyboardShortcutGroup> list, @Nullable Menu menu, int i) {
        Intrinsics.checkNotNullParameter(list, "data");
        this.b.onProvideKeyboardShortcuts(list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.b.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(@NotNull WindowManager.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "attrs");
        this.b.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.b.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    @Nullable
    public final ActionMode onWindowStartingActionMode(@NotNull ActionMode.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.b.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    @RequiresApi(api = WorkManagerImpl.MIN_JOB_SCHEDULER_API_LEVEL)
    public final boolean onSearchRequested(@NotNull SearchEvent searchEvent) {
        Intrinsics.checkNotNullParameter(searchEvent, "searchEvent");
        return this.b.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    @RequiresApi(api = WorkManagerImpl.MIN_JOB_SCHEDULER_API_LEVEL)
    @Nullable
    public final ActionMode onWindowStartingActionMode(@NotNull ActionMode.Callback callback, int i) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.b.onWindowStartingActionMode(callback, i);
    }
}
