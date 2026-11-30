package com.disney.wdpro.photopasslib.gallery.ui;

import android.content.Context;
import android.widget.TextView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.ptr.PhotoPassPtrDisneyHeader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0019\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/PhotoPassGalleryPtrHeader;", "Lcom/disney/wdpro/photopasslib/ui/ptr/PhotoPassPtrDisneyHeader;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/commons/x;", "time", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;)V", "", "parseDates", "()V", "initCustomAttributes", "", "getPrepareRefreshMessage", "()I", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "container", "onUIRefreshPrepare", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "ptrFrameLayout", "onUIRefreshBegin", "", "getRefreshBeginMessage", "()Ljava/lang/String;", "onRefreshComplete", "Lcom/disney/wdpro/commons/x;", "month", "Ljava/lang/String;", "hour", "Ljava/util/Date;", "lastUpdated", "Ljava/util/Date;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassGalleryPtrHeader extends PhotoPassPtrDisneyHeader {
    public static final int $stable = 8;
    private String hour;

    @NotNull
    private Date lastUpdated;
    private String month;
    private com.disney.wdpro.commons.x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoPassGalleryPtrHeader(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.lastUpdated = new Date();
    }

    private final void parseDates() {
        com.disney.wdpro.commons.x xVar = this.time;
        com.disney.wdpro.commons.x xVar2 = null;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("time");
            xVar = null;
        }
        String str = xVar.E().format(this.lastUpdated);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.month = str;
        com.disney.wdpro.commons.x xVar3 = this.time;
        if (xVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("time");
        } else {
            xVar2 = xVar3;
        }
        String str2 = xVar2.C().format(this.lastUpdated);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        this.hour = str2;
    }

    @Override // com.disney.wdpro.photopasslib.ui.ptr.PhotoPassPtrDisneyHeader
    protected int getPrepareRefreshMessage() {
        return R.string.pp_pull_to_refresh;
    }

    @Override // com.disney.wdpro.photopasslib.ui.ptr.PhotoPassPtrDisneyHeader
    @NotNull
    protected String getRefreshBeginMessage() {
        return "";
    }

    @Override // com.disney.wdpro.photopasslib.ui.ptr.PhotoPassPtrDisneyHeader
    protected void initCustomAttributes() {
    }

    @Override // com.disney.wdpro.photopasslib.ui.ptr.PhotoPassPtrDisneyHeader
    protected void onRefreshComplete() {
        this.lastUpdated = new Date();
        parseDates();
    }

    @Override // com.disney.wdpro.photopasslib.ui.ptr.PhotoPassPtrDisneyHeader
    public void onUIRefreshBegin(@NotNull PtrBaseContainer ptrFrameLayout) {
        Intrinsics.checkNotNullParameter(ptrFrameLayout, "ptrFrameLayout");
        super.onUIRefreshBegin(ptrFrameLayout);
        TextView messageTextView = getMessageTextView();
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getResources().getString(R.string.pp_last_updated));
        String str = this.month;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("month");
            str = null;
        }
        String str3 = this.hour;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hour");
        } else {
            str2 = str3;
        }
        String str4 = String.format(strAsPhotoPassGlueText, Arrays.copyOf(new Object[]{str, str2}, 2));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        messageTextView.setText(str4);
    }

    @Override // com.disney.wdpro.photopasslib.ui.ptr.PhotoPassPtrDisneyHeader
    public void onUIRefreshPrepare(@NotNull PtrBaseContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        super.onUIRefreshPrepare(container);
        TextView messageTextView = getMessageTextView();
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getResources().getString(R.string.pp_last_updated));
        String str = this.month;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("month");
            str = null;
        }
        String str3 = this.hour;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hour");
        } else {
            str2 = str3;
        }
        String str4 = String.format(strAsPhotoPassGlueText, Arrays.copyOf(new Object[]{str, str2}, 2));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        messageTextView.setText(str4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PhotoPassGalleryPtrHeader(@NotNull Context context, @NotNull com.disney.wdpro.commons.x xVar) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
        parseDates();
    }
}
