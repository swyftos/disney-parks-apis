package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.DpepDatabasePlugin;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/CollectablesUIConfigs;", C4Constants.LogDomain.DEFAULT, DpepDatabasePlugin.SECTIONS_PROPERTY, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/CollectablesSection;", "<init>", "(Ljava/util/List;)V", "getSections", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CollectablesUIConfigs {
    public static final int $stable = 8;
    private final List<CollectablesSection> sections;

    public CollectablesUIConfigs(List<CollectablesSection> list) {
        Intrinsics.checkNotNullParameter(list, DpepDatabasePlugin.SECTIONS_PROPERTY);
        this.sections = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectablesUIConfigs copy$default(CollectablesUIConfigs collectablesUIConfigs, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = collectablesUIConfigs.sections;
        }
        return collectablesUIConfigs.copy(list);
    }

    public final List<CollectablesSection> component1() {
        return this.sections;
    }

    public final CollectablesUIConfigs copy(List<CollectablesSection> sections) {
        Intrinsics.checkNotNullParameter(sections, DpepDatabasePlugin.SECTIONS_PROPERTY);
        return new CollectablesUIConfigs(sections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CollectablesUIConfigs) && Intrinsics.areEqual(this.sections, ((CollectablesUIConfigs) other).sections);
    }

    public final List<CollectablesSection> getSections() {
        return this.sections;
    }

    public int hashCode() {
        return this.sections.hashCode();
    }

    public String toString() {
        return "CollectablesUIConfigs(sections=" + this.sections + ")";
    }
}
