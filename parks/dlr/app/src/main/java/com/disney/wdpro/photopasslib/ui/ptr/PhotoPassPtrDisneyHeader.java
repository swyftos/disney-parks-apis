package com.disney.wdpro.photopasslib.ui.ptr;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.widget.pull_to_refresh.indicator.a;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import e80.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H$¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH$¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H$¢\u0006\u0004\b\u0011\u0010\tJ\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J/\u0010!\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/ptr/PhotoPassPtrDisneyHeader;", "Landroid/widget/FrameLayout;", "Le80/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "initView", "()V", "initCustomAttributes", "", "getPrepareRefreshMessage", "()I", "", "getRefreshBeginMessage", "()Ljava/lang/String;", "onRefreshComplete", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "container", "onUIRefreshPrepare", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "ptrFrameLayout", "onUIRefreshBegin", "onUIReset", "onUIRefreshComplete", "frame", "", "isUnderTouch", "", "status", "Lcom/disney/wdpro/support/widget/pull_to_refresh/indicator/a;", "ptrIndicator", "onUIPositionChange", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;ZBLcom/disney/wdpro/support/widget/pull_to_refresh/indicator/a;)V", "Landroid/widget/TextView;", "messageTextView", "Landroid/widget/TextView;", "getMessageTextView", "()Landroid/widget/TextView;", "setMessageTextView", "(Landroid/widget/TextView;)V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PhotoPassPtrDisneyHeader extends FrameLayout implements c {
    public static final int $stable = 8;
    protected TextView messageTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPassPtrDisneyHeader(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    private final void initView() {
        View viewInflate = View.inflate(getContext(), R.layout.pull_to_refresh_photopass_header, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View viewFindViewById = viewInflate.findViewById(R.id.textview_ptr_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setMessageTextView((TextView) viewFindViewById);
        addView(viewInflate);
        initCustomAttributes();
    }

    @NotNull
    protected final TextView getMessageTextView() {
        TextView textView = this.messageTextView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
        return null;
    }

    protected abstract int getPrepareRefreshMessage();

    @NotNull
    protected abstract String getRefreshBeginMessage();

    protected abstract void initCustomAttributes();

    protected abstract void onRefreshComplete();

    public void onUIPositionChange(@NotNull PtrBaseContainer frame, boolean isUnderTouch, byte status, @NotNull a ptrIndicator) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(ptrIndicator, "ptrIndicator");
    }

    public void onUIRefreshBegin(@NotNull PtrBaseContainer ptrFrameLayout) {
        Intrinsics.checkNotNullParameter(ptrFrameLayout, "ptrFrameLayout");
        getMessageTextView().setText(getRefreshBeginMessage());
    }

    public void onUIRefreshComplete(@NotNull PtrBaseContainer ptrFrameLayout) {
        Intrinsics.checkNotNullParameter(ptrFrameLayout, "ptrFrameLayout");
        onRefreshComplete();
    }

    public void onUIRefreshPrepare(@NotNull PtrBaseContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        getMessageTextView().setText(getPrepareRefreshMessage());
    }

    public void onUIReset(@NotNull PtrBaseContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    protected final void setMessageTextView(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.messageTextView = textView;
    }
}
