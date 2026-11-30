package com.disney.wdpro.share_lib;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0002¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/share_lib/BitmapConvertHelper;", "", "<init>", "()V", "recycleViewConvertCache", "", "view", "Landroidx/recyclerview/widget/RecyclerView;", "callBack", "Lcom/disney/wdpro/share_lib/BitmapConvertHelper$IBitmapConvertCallBack;", "recycleViewConvert", "captureVisibleRecyclerView", "Landroid/graphics/Bitmap;", "recyclerView", "captureVisibleView", "Landroid/view/View;", "cropBitmap", "context", "Landroid/content/Context;", "bitmap", "IBitmapConvertCallBack", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BitmapConvertHelper {
    public static final BitmapConvertHelper INSTANCE = new BitmapConvertHelper();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/share_lib/BitmapConvertHelper$IBitmapConvertCallBack;", "", "onResult", "", "bitmap", "Landroid/graphics/Bitmap;", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IBitmapConvertCallBack {
        void onResult(Bitmap bitmap);
    }

    private BitmapConvertHelper() {
    }

    private final Bitmap captureVisibleRecyclerView(RecyclerView recyclerView) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(recyclerView.getWidth(), recyclerView.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        recyclerView.draw(new Canvas(bitmapCreateBitmap));
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return cropBitmap(context, bitmapCreateBitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap cropBitmap(Context context, Bitmap bitmap) {
        int width = (int) (((double) bitmap.getWidth()) * 0.055d);
        int width2 = bitmap.getWidth() - (width * 2);
        if (width2 <= 0) {
            width2 = bitmap.getWidth();
        }
        int i = (int) (4 * context.getResources().getDisplayMetrics().density);
        int height = bitmap.getHeight() - (i * 2);
        if (height <= 0) {
            height = bitmap.getHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, width, i, width2, height);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final Bitmap captureVisibleView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public final void recycleViewConvert(final RecyclerView view, final IBitmapConvertCallBack callBack) {
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView.Adapter adapter = view.getAdapter();
        if (adapter == null || adapter.getItemCount() <= 0) {
            if (callBack != null) {
                callBack.onResult(null);
                return;
            }
            return;
        }
        view.scrollTo(0, 0);
        final int measuredHeight = view.getMeasuredHeight();
        final int iComputeVerticalScrollRange = view.computeVerticalScrollRange();
        if (iComputeVerticalScrollRange <= 0) {
            if (callBack != null) {
                callBack.onResult(null);
                return;
            }
            return;
        }
        final ArrayList arrayList = new ArrayList();
        arrayList.clear();
        if (iComputeVerticalScrollRange > measuredHeight) {
            final Canvas canvas = new Canvas();
            final int[] iArr = {0};
            view.postDelayed(new Runnable() { // from class: com.disney.wdpro.share_lib.BitmapConvertHelper.recycleViewConvert.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    int height = 0;
                    if (iArr[0] + measuredHeight < iComputeVerticalScrollRange) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), measuredHeight, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                        canvas.setBitmap(bitmapCreateBitmap);
                        view.draw(canvas);
                        arrayList.add(bitmapCreateBitmap);
                        int[] iArr2 = iArr;
                        int i = iArr2[0];
                        int i2 = measuredHeight;
                        iArr2[0] = i + i2;
                        view.scrollBy(0, i2);
                        view.postDelayed(this, 200L);
                    } else {
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), measuredHeight, Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
                        canvas.setBitmap(bitmapCreateBitmap2);
                        view.draw(canvas);
                        arrayList.add(bitmapCreateBitmap2);
                        if (arrayList.isEmpty()) {
                            IBitmapConvertCallBack iBitmapConvertCallBack = callBack;
                            if (iBitmapConvertCallBack != null) {
                                iBitmapConvertCallBack.onResult(null);
                            }
                        } else {
                            Iterator<T> it = arrayList.iterator();
                            int height2 = 0;
                            while (it.hasNext()) {
                                height2 += ((Bitmap) it.next()).getHeight();
                            }
                            int i3 = height2 - iComputeVerticalScrollRange;
                            if (arrayList.size() > 1 && i3 > 0) {
                                Bitmap bitmap = (Bitmap) CollectionsKt.last((List) arrayList);
                                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmap, 0, i3, bitmap.getWidth(), bitmap.getHeight() - i3);
                                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap3, "createBitmap(...)");
                                List<Bitmap> list = arrayList;
                                list.set(list.size() - 1, bitmapCreateBitmap3);
                                try {
                                    bitmap.recycle();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            Iterator<T> it2 = arrayList.iterator();
                            int height3 = 0;
                            while (it2.hasNext()) {
                                height3 += ((Bitmap) it2.next()).getHeight();
                            }
                            Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(view.getWidth(), height3, Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap4, "createBitmap(...)");
                            Canvas canvas2 = new Canvas(bitmapCreateBitmap4);
                            for (Bitmap bitmap2 : arrayList) {
                                canvas2.drawBitmap(bitmap2, 0.0f, height, (Paint) null);
                                height += bitmapCreateBitmap2.getHeight();
                                try {
                                    bitmap2.recycle();
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                            arrayList.clear();
                            IBitmapConvertCallBack iBitmapConvertCallBack2 = callBack;
                            if (iBitmapConvertCallBack2 != null) {
                                BitmapConvertHelper bitmapConvertHelper = BitmapConvertHelper.INSTANCE;
                                Context context = view.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                iBitmapConvertCallBack2.onResult(bitmapConvertHelper.cropBitmap(context, bitmapCreateBitmap4));
                            }
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 1000L);
        } else {
            Bitmap bitmapCaptureVisibleRecyclerView = captureVisibleRecyclerView(view);
            if (callBack != null) {
                callBack.onResult(bitmapCaptureVisibleRecyclerView);
            }
        }
    }

    public final void recycleViewConvertCache(RecyclerView view, IBitmapConvertCallBack callBack) {
        Intrinsics.checkNotNullParameter(view, "view");
        RecyclerView.Adapter adapter = view.getAdapter();
        if (adapter == null || adapter.getItemCount() <= 0) {
            if (callBack != null) {
                callBack.onResult(null);
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        int itemCount = adapter.getItemCount();
        int measuredHeight = 0;
        for (int i = 0; i < itemCount; i++) {
            RecyclerView.ViewHolder viewHolderCreateViewHolder = adapter.createViewHolder(view, adapter.getItemViewType(i));
            adapter.onBindViewHolder(viewHolderCreateViewHolder, i);
            viewHolderCreateViewHolder.itemView.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            View view2 = viewHolderCreateViewHolder.itemView;
            view2.layout(0, 0, view2.getMeasuredWidth(), viewHolderCreateViewHolder.itemView.getMeasuredHeight());
            viewHolderCreateViewHolder.itemView.setDrawingCacheEnabled(true);
            viewHolderCreateViewHolder.itemView.buildDrawingCache();
            Bitmap drawingCache = viewHolderCreateViewHolder.itemView.getDrawingCache();
            Intrinsics.checkNotNullExpressionValue(drawingCache, "getDrawingCache(...)");
            arrayList.add(drawingCache);
            measuredHeight += viewHolderCreateViewHolder.itemView.getMeasuredHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), measuredHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        int size = arrayList.size();
        int height = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Bitmap bitmap = (Bitmap) arrayList.get(i2);
            canvas.drawBitmap(bitmap, 0.0f, height, (Paint) null);
            height += bitmap.getHeight();
        }
        if (callBack != null) {
            callBack.onResult(bitmapCreateBitmap);
        }
    }
}
