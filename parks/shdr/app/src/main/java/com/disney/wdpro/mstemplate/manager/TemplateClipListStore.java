package com.disney.wdpro.mstemplate.manager;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.mstemplate.bean.TemplateClip;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006J\u0014\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\bJ\b\u0010\u0016\u001a\u00020\bH\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/TemplateClipListStore;", "", "<init>", "()V", "data", "", "Lcom/disney/wdpro/mstemplate/bean/TemplateClip;", "init", "", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "", MyPlanTrackingConstants.ADD_CAT_NAME, MapController.ITEM_LAYER_TAG, "addAll", FacilityTypeSelectorFragment.ITEMS_ARGS, "getAll", "get", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "", "update", "removeAt", "clear", "ensureList", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateClipListStore {
    public static final TemplateClipListStore INSTANCE = new TemplateClipListStore();
    private static List<TemplateClip> data;

    private TemplateClipListStore() {
    }

    private final void ensureList() {
        if (data == null) {
            data = new ArrayList();
        }
    }

    public final synchronized void add(TemplateClip item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ensureList();
        List<TemplateClip> list = data;
        if (list != null) {
            list.add(item);
        }
    }

    public final synchronized void addAll(List<TemplateClip> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ensureList();
        List<TemplateClip> list = data;
        if (list != null) {
            list.addAll(items);
        }
    }

    public final synchronized void clear() {
        try {
            List<TemplateClip> list = data;
            if (list != null) {
                list.clear();
            }
            data = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final TemplateClip get(int index) {
        List<TemplateClip> list = data;
        if (list != null) {
            return (TemplateClip) CollectionsKt.getOrNull(list, index);
        }
        return null;
    }

    public final List<TemplateClip> getAll() {
        List<TemplateClip> list = data;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final synchronized void init(List<TemplateClip> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        data = CollectionsKt.toMutableList((Collection) list);
    }

    public final synchronized void removeAt(int index) {
        List<TemplateClip> list = data;
        if (list != null && index >= 0 && index < list.size()) {
            list.remove(index);
        }
    }

    public final synchronized void update(int index, TemplateClip item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<TemplateClip> list = data;
        if (list != null && index >= 0 && index < list.size()) {
            list.set(index, item);
        }
    }
}
