package com.disney.wdpro.tangram.support;

import android.util.LruCache;
import android.view.View;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RouteData;
import com.disney.wdpro.tangram.util.TangramUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bJ\u0014\u0010\f\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bJ \u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\tJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0006\u0010\u0017\u001a\u00020\u0007R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/tangram/support/ClickEventsSupport;", "Lcom/disney/wdpro/tangram/support/CellClickHandle;", "<init>", "()V", "clickChainList", "", "addHandles", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "", "handles", "", "removeHandle", "onClicking", "targetView", "Landroid/view/View;", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "eventType", "handleNavigation", "", "routeData", "Lcom/disney/wdpro/tangram/config/model/RouteData;", "destroy", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ClickEventsSupport implements CellClickHandle {
    private final List<CellClickHandle> clickChainList;

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.support.ClickEventsSupport$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2 {
        AnonymousClass1(Object obj) {
            super(2, obj, ClickEventsSupport.class, "handleNavigation", "handleNavigation(Landroid/view/View;Lcom/disney/wdpro/tangram/config/model/RouteData;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Boolean invoke(View p0, RouteData p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return Boolean.valueOf(((ClickEventsSupport) this.receiver).handleNavigation(p0, p1));
        }
    }

    public ClickEventsSupport() {
        ArrayList arrayList = new ArrayList();
        this.clickChainList = arrayList;
        arrayList.add(new NavigationHandle(new AnonymousClass1(this)));
    }

    public static /* synthetic */ void addHandles$default(ClickEventsSupport clickEventsSupport, int i, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addHandles");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        clickEventsSupport.addHandles(i, list);
    }

    public final void addHandles(int index, List<? extends CellClickHandle> handles) {
        Intrinsics.checkNotNullParameter(handles, "handles");
        this.clickChainList.addAll(index, handles);
    }

    public final void destroy() {
    }

    public boolean handleNavigation(View targetView, RouteData routeData) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        return false;
    }

    public final void onClicking(View targetView, BaseData baseData, int eventType) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        String str = "onClicking" + targetView.hashCode();
        LruCache<String, Long> lruCache = TangramUtils.clickLruCache;
        Long l = lruCache.get(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        lruCache.put(str, Long.valueOf(jCurrentTimeMillis));
        if (l == null || jCurrentTimeMillis - l.longValue() >= 1500) {
            Iterator<T> it = this.clickChainList.iterator();
            while (it.hasNext()) {
                if (((CellClickHandle) it.next()).onClickHandle(targetView, baseData, eventType)) {
                    return;
                }
            }
            onClickHandle(targetView, baseData, eventType);
        }
    }

    public final void removeHandle(List<? extends CellClickHandle> handles) {
        Intrinsics.checkNotNullParameter(handles, "handles");
        this.clickChainList.removeAll(handles);
    }
}
