package com.disney.wdpro.profile_ui.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.model.adapter_items.ProfileLandingRowItem;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileLandingRows.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\r\u001a\u00020\u000eR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "", "()V", "items", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "addItemWithIcon", "titleResourceId", "", "actionType", "addItemWithoutIcon", "getItems", "", "adult", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProfileLandingRows.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileLandingRows.kt\ncom/disney/wdpro/profile_ui/model/ProfileLandingRows\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n766#2:36\n857#2,2:37\n*S KotlinDebug\n*F\n+ 1 ProfileLandingRows.kt\ncom/disney/wdpro/profile_ui/model/ProfileLandingRows\n*L\n23#1:36\n23#1:37,2\n*E\n"})
public final class ProfileLandingRows {
    private final List<ProfileLandingRowItem> items;

    public ProfileLandingRows() {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList()");
        this.items = arrayListNewArrayList;
    }

    public final List<ProfileLandingRowItem> getItems(boolean adult) {
        if (!adult) {
            List<ProfileLandingRowItem> list = this.items;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ProfileLandingRowItem) obj).getActionType() != 2) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return this.items;
    }

    public final ProfileLandingRows addItemWithIcon(int titleResourceId, int actionType) {
        this.items.add(new ProfileLandingRowItem(titleResourceId, actionType, true));
        return this;
    }

    public final ProfileLandingRows addItemWithoutIcon(int titleResourceId, int actionType) {
        this.items.add(new ProfileLandingRowItem(titleResourceId, actionType, false));
        return this;
    }
}
