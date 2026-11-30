package hq0;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.Observable;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public class j extends Observable implements Window.Callback {
    public static int b = 7577;
    public static int c = 8509;
    private static final HandlerThread d = new HandlerThread(s0.b("bD^[ZwBKgHFFIH^"));
    private static boolean e = false;

    /* JADX INFO: Incorrect field signature: Llong; */
    private final Window.Callback a;

    class a implements Runnable {
        final /* synthetic */ MotionEvent a;
        final /* synthetic */ int b;

        a(MotionEvent motionEvent, int i) {
            this.a = motionEvent;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.a(this.a, this.b);
        }
    }

    j(Window.Callback callback) {
        this.a = callback;
        if (e) {
            HandlerThread handlerThread = d;
            if (handlerThread.isAlive()) {
                return;
            }
            handlerThread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(MotionEvent motionEvent, int i) {
        int i2;
        int i3;
        int i4 = 1;
        w0.d = 1;
        w0.e = 1;
        setChanged();
        if (i != 1) {
            i4 = 0;
        } else if ((c ^ 8509) != 0) {
            if (b <= 7576) {
                do {
                    i3 = b;
                } while (i3 + 39 != 30);
                b = ((i3 + i3) % 97) * 83;
            }
            while (true) {
                i2 = c;
                int i5 = i2 + 26;
                if (i5 != 39) {
                    if (i5 == 175) {
                        c = (i2 + i2) * 80;
                        if ((b ^ 7577) == 0) {
                            break;
                        }
                        while (true) {
                            int i6 = b;
                            int i7 = i6 + 52;
                            if (i7 == 6) {
                                while (true) {
                                    b = (b + i6) ^ 6515;
                                }
                            } else if (i7 != 49) {
                                if (i7 != 68) {
                                    if (i7 == 187) {
                                        b = (i6 * 19) % 56;
                                    }
                                }
                                b = ((b * 75) >> 5) ^ 1659;
                            } else {
                                while (true) {
                                    b = ((b % 46) % 63) * 4;
                                }
                            }
                        }
                    } else if (i5 == 245) {
                        c = (c + i2) % 91;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                c = (c % 26) + i2;
                c = (c + i2) % 91;
            }
        }
        notifyObservers(new g0(motionEvent, i4, i));
    }

    private void b(MotionEvent motionEvent, int i) {
        try {
            if (e) {
                HandlerThread handlerThread = d;
                if (handlerThread.isAlive()) {
                    new Handler(handlerThread.getLooper()).post(new a(motionEvent, i));
                    return;
                }
            }
            a(motionEvent, i);
        } catch (Exception e2) {
            f0.b(e2);
        }
    }

    public static boolean d() {
        return e;
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.a.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.a.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (action == 0) {
            b(motionEventObtain, 2);
        } else if (action == 1) {
            b(motionEventObtain, 3);
        } else if (action == 2) {
            b(motionEventObtain, 1);
        } else if (action == 5) {
            b(motionEventObtain, 2);
        } else if (action == 6) {
            b(motionEventObtain, 3);
        }
        return this.a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public void onActionModeFinished(ActionMode actionMode) {
        this.a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public void onActionModeStarted(ActionMode actionMode) {
        this.a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.a.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        return this.a.onCreatePanelMenu(i, menu);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i) {
        return this.a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return this.a.onMenuOpened(i, menu);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        this.a.onPanelClosed(i, menu);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return this.a.onPreparePanel(i, view, menu);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.a.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public boolean onSearchRequested(SearchEvent searchEvent) {
        return this.a.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        return this.a.onWindowStartingActionMode(callback, i);
    }
}
