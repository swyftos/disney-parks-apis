package YU;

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
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.Observable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class R extends Observable implements Window.Callback {
    private final Window.Callback XdFDJV;
    private static final HandlerThread xUXHUN = new HandlerThread(CircleProgressBar.zw("Z\\Y[B\\OCo@N~aAP"));
    private static boolean UVupnF = false;

    class G implements Runnable {

        /* JADX INFO: Incorrect field signature: LECg; */
        final /* synthetic */ int nSKxBH;
        final /* synthetic */ MotionEvent qCskjD;

        G(MotionEvent motionEvent, int i) {
            this.qCskjD = motionEvent;
            this.nSKxBH = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Q.iVJNGf = 1;
            Q.iIwKxB = 1;
            R.this.setChanged();
            R r = R.this;
            MotionEvent motionEvent = this.qCskjD;
            int i = this.nSKxBH;
            r.notifyObservers(new UX(motionEvent, i != 1 ? 0 : 1, i));
        }
    }

    R(Window.Callback callback) {
        this.XdFDJV = callback;
        if (UVupnF) {
            HandlerThread handlerThread = xUXHUN;
            if (handlerThread.isAlive()) {
                return;
            }
            handlerThread.start();
        }
    }

    private void FOOqeM(MotionEvent motionEvent, int i) {
        try {
            if (UVupnF) {
                HandlerThread handlerThread = xUXHUN;
                if (handlerThread.isAlive()) {
                    new Handler(handlerThread.getLooper()).post(new G(motionEvent, i));
                    return;
                }
            }
            int i2 = 1;
            Q.iVJNGf = 1;
            Q.iIwKxB = 1;
            setChanged();
            if (i != 1) {
                i2 = 0;
            }
            notifyObservers(new UX(motionEvent, i2, i));
        } catch (Exception e) {
            UB.logException(e);
        }
    }

    public static boolean isBackgroundProcess() {
        return UVupnF;
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.XdFDJV.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.XdFDJV.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.XdFDJV.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.XdFDJV.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (action == 0) {
            FOOqeM(motionEventObtain, 2);
        } else if (action == 1) {
            FOOqeM(motionEventObtain, 3);
        } else if (action == 2) {
            FOOqeM(motionEventObtain, 1);
        } else if (action == 5) {
            FOOqeM(motionEventObtain, 2);
        } else if (action == 6) {
            FOOqeM(motionEventObtain, 3);
        }
        return this.XdFDJV.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.XdFDJV.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public void onActionModeFinished(ActionMode actionMode) {
        this.XdFDJV.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public void onActionModeStarted(ActionMode actionMode) {
        this.XdFDJV.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.XdFDJV.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.XdFDJV.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        return this.XdFDJV.onCreatePanelMenu(i, menu);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i) {
        return this.XdFDJV.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.XdFDJV.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.XdFDJV.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i, Menu menu) {
        return this.XdFDJV.onMenuOpened(i, menu);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        this.XdFDJV.onPanelClosed(i, menu);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        return this.XdFDJV.onPreparePanel(i, view, menu);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.XdFDJV.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public boolean onSearchRequested(SearchEvent searchEvent) {
        return this.XdFDJV.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.XdFDJV.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        this.XdFDJV.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.XdFDJV.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    @SuppressLint({"NewApi"})
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        return this.XdFDJV.onWindowStartingActionMode(callback, i);
    }
}
