package com.disney.wdpro.mstemplate.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MultiThumbnailSequenceView2 extends MultiThumbnailSequenceView {
    private static final long TIME_DELAY = 40;
    private static final int TOUCH_ID = -1000;

    @SuppressLint({"HandlerLeak"})
    Handler handler;
    private OnScrollListener mScrollListener;

    public interface OnScrollListener {
        void onScrollChanged(int i, int i2);

        void onScrollStopped();

        void onSeekingTimeline();
    }

    public MultiThumbnailSequenceView2(Context context) {
        super(context);
        this.handler = new Handler() { // from class: com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                super.handleMessage(message);
                View view = (View) message.obj;
                if (message.what == -1000) {
                    if (MultiThumbnailSequenceView2.this.isFinishScroll()) {
                        MultiThumbnailSequenceView2.this.handleStop();
                        MultiThumbnailSequenceView2.this.handler.removeMessages(-1000);
                    } else {
                        Handler handler = MultiThumbnailSequenceView2.this.handler;
                        handler.sendMessageDelayed(handler.obtainMessage(-1000, view), MultiThumbnailSequenceView2.TIME_DELAY);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    public MultiThumbnailSequenceView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.handler = new Handler() { // from class: com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                super.handleMessage(message);
                View view = (View) message.obj;
                if (message.what == -1000) {
                    if (MultiThumbnailSequenceView2.this.isFinishScroll()) {
                        MultiThumbnailSequenceView2.this.handleStop();
                        MultiThumbnailSequenceView2.this.handler.removeMessages(-1000);
                    } else {
                        Handler handler = MultiThumbnailSequenceView2.this.handler;
                        handler.sendMessageDelayed(handler.obtainMessage(-1000, view), MultiThumbnailSequenceView2.TIME_DELAY);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    public MultiThumbnailSequenceView2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.handler = new Handler() { // from class: com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                super.handleMessage(message);
                View view = (View) message.obj;
                if (message.what == -1000) {
                    if (MultiThumbnailSequenceView2.this.isFinishScroll()) {
                        MultiThumbnailSequenceView2.this.handleStop();
                        MultiThumbnailSequenceView2.this.handler.removeMessages(-1000);
                    } else {
                        Handler handler = MultiThumbnailSequenceView2.this.handler;
                        handler.sendMessageDelayed(handler.obtainMessage(-1000, view), MultiThumbnailSequenceView2.TIME_DELAY);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    public MultiThumbnailSequenceView2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.handler = new Handler() { // from class: com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView2.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                NBSRunnableInstrumentation.preRunMethod(this);
                super.handleMessage(message);
                View view = (View) message.obj;
                if (message.what == -1000) {
                    if (MultiThumbnailSequenceView2.this.isFinishScroll()) {
                        MultiThumbnailSequenceView2.this.handleStop();
                        MultiThumbnailSequenceView2.this.handler.removeMessages(-1000);
                    } else {
                        Handler handler = MultiThumbnailSequenceView2.this.handler;
                        handler.sendMessageDelayed(handler.obtainMessage(-1000, view), MultiThumbnailSequenceView2.TIME_DELAY);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStop() {
        OnScrollListener onScrollListener = this.mScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollStopped();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFinishScroll() {
        try {
            Field declaredField = MultiThumbnailSequenceView2.class.getSuperclass().getSuperclass().getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Method method = declaredField.getType().getMethod("isFinished", null);
            method.setAccessible(true);
            return ((Boolean) method.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return false;
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
            return false;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return false;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return false;
        }
    }

    public OnScrollListener getScrollListener() {
        return this.mScrollListener;
    }

    @Override // com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView, android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        OnScrollListener onScrollListener = this.mScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollChanged(i, i3);
        }
    }

    @Override // com.disney.wdpro.mstemplate.view.MultiThumbnailSequenceView, android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            OnScrollListener onScrollListener = this.mScrollListener;
            if (onScrollListener != null) {
                onScrollListener.onSeekingTimeline();
            }
        } else if (action == 1) {
            Handler handler = this.handler;
            handler.sendMessageDelayed(handler.obtainMessage(-1000, this), 0L);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setScrollListener(OnScrollListener onScrollListener) {
        this.mScrollListener = onScrollListener;
    }
}
