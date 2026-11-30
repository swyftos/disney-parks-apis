package com.disney.wdpro.profile_ui.model;

import com.disney.wdpro.profile_ui.model.adapter_items.ProfileLandingRowItem;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u0018\u0010\u000f\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/ProfileLandingRows;", "", "<init>", "()V", "items", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "getItems", "", "adult", "", "addItemWithIcon", "titleResourceId", "", "actionType", "addItemWithoutIcon", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileLandingRows.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileLandingRows.kt\ncom/disney/wdpro/profile_ui/model/ProfileLandingRows\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n774#2:37\n865#2,2:38\n*S KotlinDebug\n*F\n+ 1 ProfileLandingRows.kt\ncom/disney/wdpro/profile_ui/model/ProfileLandingRows\n*L\n24#1:37\n24#1:38,2\n*E\n"})
public final class ProfileLandingRows {

    @NotNull
    private final List<ProfileLandingRowItem> items;

    public ProfileLandingRows() {
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.items = arrayListI;
    }

    @NotNull
    public final ProfileLandingRows addItemWithIcon(int titleResourceId, int actionType) {
        this.items.add(new ProfileLandingRowItem(titleResourceId, actionType, true));
        return this;
    }

    @NotNull
    public final ProfileLandingRows addItemWithoutIcon(int titleResourceId, int actionType) {
        this.items.add(new ProfileLandingRowItem(titleResourceId, actionType, false));
        return this;
    }

    @NotNull
    public final List<ProfileLandingRowItem> getItems(boolean adult) {
        if (adult) {
            return this.items;
        }
        List<ProfileLandingRowItem> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ProfileLandingRowItem) obj).getActionType() != 2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
