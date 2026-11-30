package com.disney.wdpro.tangram_ui.notification;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\u001a\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0016\u0010\u001f\u001a\u00020\u00182\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006J\u0010\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u0012J\u0006\u0010#\u001a\u00020\u0018R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/MarqueeViewBaseAdapter;", "T", "", "<init>", "()V", "beans", "", "getBeans", "()Ljava/util/List;", "setBeans", "(Ljava/util/List;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "mOnDataChangedListener", "Lcom/disney/wdpro/tangram_ui/notification/MarqueeViewBaseAdapter$OnDataChangedListener;", "onCreateView", "Landroid/view/View;", "parent", "Landroid/view/ViewGroup;", "onBindView", "", "view", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "itemCount", "getItemCount", "()I", "setDates", "dates", "setOnDataChangedListener", "onDataChangedListener", "notifyDataChanged", "OnDataChangedListener", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class MarqueeViewBaseAdapter<T> {
    private List<? extends T> beans;
    private Context context;
    private OnDataChangedListener mOnDataChangedListener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/MarqueeViewBaseAdapter$OnDataChangedListener;", "", "onChanged", "", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnDataChangedListener {
        void onChanged();
    }

    protected final List<T> getBeans() {
        return this.beans;
    }

    protected final Context getContext() {
        return this.context;
    }

    public final int getItemCount() {
        List<? extends T> list = this.beans;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void notifyDataChanged() {
        OnDataChangedListener onDataChangedListener = this.mOnDataChangedListener;
        if (onDataChangedListener != null) {
            Intrinsics.checkNotNull(onDataChangedListener);
            onDataChangedListener.onChanged();
        }
    }

    public abstract void onBindView(View view, int position);

    public abstract View onCreateView(ViewGroup parent);

    protected final void setBeans(List<? extends T> list) {
        this.beans = list;
    }

    protected final void setContext(Context context) {
        this.context = context;
    }

    public final void setDates(List<? extends T> dates) {
        this.beans = dates;
        notifyDataChanged();
    }

    public final void setOnDataChangedListener(OnDataChangedListener onDataChangedListener) {
        this.mOnDataChangedListener = onDataChangedListener;
    }
}
