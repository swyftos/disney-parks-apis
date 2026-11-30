package com.disney.wdpro.tangram.structure.viewcreator;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.tangram.R;
import com.disney.wdpro.tangram.TangramBuilder;
import com.disney.wdpro.tangram.structure.viewcreator.ViewHolderCreator.ViewHolder;
import com.disney.wdpro.tangram.util.LogUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0018*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u0002*\n\b\u0001\u0010\u0003*\u0004\u0018\u00010\u00042\u00020\u0005:\u0002\u0017\u0018B-\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/tangram/structure/viewcreator/ViewHolderCreator;", "VH", "Lcom/disney/wdpro/tangram/structure/viewcreator/ViewHolderCreator$ViewHolder;", "V", "Landroid/view/View;", "", "mLayoutResId", "", "mViewHolderClz", "Ljava/lang/Class;", "viewClz", "<init>", "(ILjava/lang/Class;Ljava/lang/Class;)V", "getMLayoutResId", "()I", "getViewClz", "()Ljava/lang/Class;", "create", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "(Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "ViewHolder", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ViewHolderCreator<VH extends ViewHolder, V extends View> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String TAG = "ViewHolderCreator";
    private final int mLayoutResId;
    private final Class<VH> mViewHolderClz;
    private final Class<V> viewClz;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/tangram/structure/viewcreator/ViewHolderCreator$Companion;", "", "<init>", "()V", "TAG", "", "getViewHolderFromView", "Lcom/disney/wdpro/tangram/structure/viewcreator/ViewHolderCreator$ViewHolder;", "view", "Landroid/view/View;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ViewHolder getViewHolderFromView(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Object tag = view.getTag(R.id.TANGRAM_VIEW_HOLDER_TAG);
            if (tag instanceof ViewHolder) {
                return (ViewHolder) tag;
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram/structure/viewcreator/ViewHolderCreator$ViewHolder;", "", "mContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getMContext", "()Landroid/content/Context;", "onRootViewCreated", "", "view", "Landroid/view/View;", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class ViewHolder {
        private final Context mContext;

        public ViewHolder(Context mContext) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            this.mContext = mContext;
        }

        protected final Context getMContext() {
            return this.mContext;
        }

        public abstract void onRootViewCreated(View view);
    }

    public ViewHolderCreator(int i, Class<VH> mViewHolderClz, Class<V> viewClz) {
        Intrinsics.checkNotNullParameter(mViewHolderClz, "mViewHolderClz");
        Intrinsics.checkNotNullParameter(viewClz, "viewClz");
        this.mLayoutResId = i;
        this.mViewHolderClz = mViewHolderClz;
        this.viewClz = viewClz;
    }

    public final V create(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            V vCast = this.viewClz.cast(LayoutInflater.from(context).inflate(this.mLayoutResId, parent, false));
            ViewHolder viewHolder = (VH) this.mViewHolderClz.getConstructor(Context.class).newInstance(context);
            if (viewHolder == null) {
                return null;
            }
            viewHolder.onRootViewCreated(vCast);
            if (vCast == null) {
                return vCast;
            }
            vCast.setTag(R.id.TANGRAM_VIEW_HOLDER_TAG, viewHolder);
            return vCast;
        } catch (Exception e) {
            if (TangramBuilder.isPrintLog()) {
                LogUtils.e(TAG, "Exception when inflate layout: " + context.getResources().getResourceName(this.mLayoutResId) + " stack: " + Log.getStackTraceString(e), e);
            }
            return null;
        }
    }

    public final int getMLayoutResId() {
        return this.mLayoutResId;
    }

    public final Class<V> getViewClz() {
        return this.viewClz;
    }
}
