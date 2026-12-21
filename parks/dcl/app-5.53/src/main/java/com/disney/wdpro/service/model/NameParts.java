package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NameParts.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/service/model/NameParts;", "", "()V", "adultPrefixes", "", "Lcom/disney/wdpro/service/model/NamePart;", "getAdultPrefixes", "()Ljava/util/List;", "adultSuffixes", "getAdultSuffixes", "childPrefixes", "getChildPrefixes", "childSuffixes", "getChildSuffixes", "entries", "prefixes", "getPrefixes", "suffixes", "getSuffixes", "filterEntries", "type", "", "age", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nNameParts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NameParts.kt\ncom/disney/wdpro/service/model/NameParts\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n766#2:62\n857#2,2:63\n*S KotlinDebug\n*F\n+ 1 NameParts.kt\ncom/disney/wdpro/service/model/NameParts\n*L\n57#1:62\n57#1:63,2\n*E\n"})
public final class NameParts {
    private final List<NamePart> entries;

    public final List<NamePart> getSuffixes() {
        return filterEntries("suffix", null);
    }

    public final List<NamePart> getPrefixes() {
        return filterEntries("prefix", null);
    }

    public final List<NamePart> getChildSuffixes() {
        return filterEntries("suffix", "child");
    }

    public final List<NamePart> getChildPrefixes() {
        return filterEntries("prefix", "child");
    }

    public final List<NamePart> getAdultSuffixes() {
        return filterEntries("suffix", "adult");
    }

    public final List<NamePart> getAdultPrefixes() {
        return filterEntries("prefix", "adult");
    }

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
}
