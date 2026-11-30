package com.disney.wdpro.support.views;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebouncedTextWatcher.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007*\u0001\u000e\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0002\u001d\u001eB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J*\u0010\u0017\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J*\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/views/DebouncedTextWatcher;", "Landroid/text/TextWatcher;", "Landroidx/lifecycle/LifecycleObserver;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/disney/wdpro/support/views/DebouncedTextWatcher$Listener;", "interval", "", "(Landroidx/lifecycle/Lifecycle;Lcom/disney/wdpro/support/views/DebouncedTextWatcher$Listener;J)V", TtmlNode.ANNOTATION_POSITION_BEFORE, "", "count", "handler", "com/disney/wdpro/support/views/DebouncedTextWatcher$handler$1", "Lcom/disney/wdpro/support/views/DebouncedTextWatcher$handler$1;", TtmlNode.START, "text", "", "afterTextChanged", "", CmcdHeadersFactory.STREAMING_FORMAT_SS, "Landroid/text/Editable;", "beforeTextChanged", "", TtmlNode.ANNOTATION_POSITION_AFTER, "onTextChanged", "string", "removeMessages", "Companion", "Listener", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DebouncedTextWatcher implements TextWatcher, LifecycleObserver {
    private static final int TEXT_CHANGED_MSG = 1;
    private int before;
    private int count;
    private final DebouncedTextWatcher$handler$1 handler;
    private final long interval;
    private final Lifecycle lifecycle;
    private final Listener listener;
    private int start;
    private String text;

    /* JADX INFO: compiled from: DebouncedTextWatcher.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/views/DebouncedTextWatcher$Listener;", "", "onDebouncedTextChanged", "", "string", "", TtmlNode.START, "", TtmlNode.ANNOTATION_POSITION_BEFORE, "count", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface Listener {
        void onDebouncedTextChanged(CharSequence string, int start, int before, int count);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DebouncedTextWatcher(Lifecycle lifecycle, Listener listener) {
        this(lifecycle, listener, 0L, 4, null);
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.disney.wdpro.support.views.DebouncedTextWatcher$handler$1] */
    public DebouncedTextWatcher(Lifecycle lifecycle, Listener listener, long j) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.lifecycle = lifecycle;
        this.listener = listener;
        this.interval = j;
        lifecycle.addObserver(this);
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.disney.wdpro.support.views.DebouncedTextWatcher$handler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                DebouncedTextWatcher debouncedTextWatcher = this.this$0;
                if (msg.what == 1) {
                    debouncedTextWatcher.listener.onDebouncedTextChanged(debouncedTextWatcher.text, debouncedTextWatcher.start, debouncedTextWatcher.before, debouncedTextWatcher.count);
                }
            }
        };
    }

    public /* synthetic */ DebouncedTextWatcher(Lifecycle lifecycle, Listener listener, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(lifecycle, listener, (i & 4) != 0 ? 300L : j);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence string, int start, int before, int count) {
        removeMessages(1);
        Message messageObtainMessage = obtainMessage(1);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "handler.obtainMessage(TEXT_CHANGED_MSG)");
        this.text = string != null ? string.toString() : null;
        this.start = start;
        this.before = before;
        this.count = count;
        sendMessageDelayed(messageObtainMessage, this.interval);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void removeMessages() {
        removeMessages(1);
    }
}
