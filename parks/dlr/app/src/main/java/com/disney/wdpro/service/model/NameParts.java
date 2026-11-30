package com.disney.wdpro.service.model;

import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.utils.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/service/model/NameParts;", "", "<init>", "()V", APIConstants.JsonKeys.ENTRIES, "", "Lcom/disney/wdpro/service/model/NamePart;", "suffixes", "getSuffixes", "()Ljava/util/List;", "prefixes", "getPrefixes", "childSuffixes", "getChildSuffixes", "childPrefixes", "getChildPrefixes", "adultSuffixes", "getAdultSuffixes", "adultPrefixes", "getAdultPrefixes", "filterEntries", "type", "", Constants.AGE, "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNameParts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NameParts.kt\ncom/disney/wdpro/service/model/NameParts\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n774#2:62\n865#2,2:63\n*S KotlinDebug\n*F\n+ 1 NameParts.kt\ncom/disney/wdpro/service/model/NameParts\n*L\n57#1:62\n57#1:63,2\n*E\n"})
public final class NameParts {

    @Nullable
    private final List<NamePart> entries;

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    private final List<NamePart> filterEntries(String type, String age) {
        List<NamePart> list = this.entries;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            NamePart namePart = (NamePart) obj;
            boolean z = false;
            if (Intrinsics.areEqual(type, namePart.getType())) {
                if (age == null) {
                    z = true;
                } else {
                    List<String> appliesTo = namePart.getAppliesTo();
                    if (appliesTo != null ? appliesTo.contains(age) : false) {
                        z = true;
                    }
                }
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<NamePart> getAdultPrefixes() {
        return filterEntries("prefix", SpecialEventCommerceConstants.ADULT);
    }

    @NotNull
    public final List<NamePart> getAdultSuffixes() {
        return filterEntries("suffix", SpecialEventCommerceConstants.ADULT);
    }

    @NotNull
    public final List<NamePart> getChildPrefixes() {
        return filterEntries("prefix", SpecialEventCommerceConstants.CHILD);
    }

    @NotNull
    public final List<NamePart> getChildSuffixes() {
        return filterEntries("suffix", SpecialEventCommerceConstants.CHILD);
    }

    @NotNull
    public final List<NamePart> getPrefixes() {
        return filterEntries("prefix", null);
    }

    @NotNull
    public final List<NamePart> getSuffixes() {
        return filterEntries("suffix", null);
    }
}
