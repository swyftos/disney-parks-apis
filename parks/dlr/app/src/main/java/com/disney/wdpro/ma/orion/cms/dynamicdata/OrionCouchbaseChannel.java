package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.dash.couchbase.i;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCouchbaseChannel;", "Lcom/disney/wdpro/dash/couchbase/i;", "", "", "completeName", "", "isMultiLanguage", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getCompleteName", "()Z", "Ljava/lang/String;", "Z", "ORION_WDW", "ORION_DLR", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OrionCouchbaseChannel implements i {
    ORION_WDW("wdw.mobile-magic-access.1_0", true),
    ORION_DLR("dlr.mobile-magic-access.1_0", true);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String completeName;
    private final boolean isMultiLanguage;

    OrionCouchbaseChannel(String str, boolean z) {
        this.completeName = str;
        this.isMultiLanguage = z;
    }

    @NotNull
    public static EnumEntries<OrionCouchbaseChannel> getEntries() {
        return $ENTRIES;
    }

    public /* bridge */ /* synthetic */ i.a getBaseName() {
        return super.getBaseName();
    }

    @NotNull
    public String getCompleteName() {
        return this.completeName;
    }

    @NotNull
    public String getName() {
        return this.completeName;
    }

    public /* bridge */ /* synthetic */ String getSimplifiedName() {
        return super.getSimplifiedName();
    }

    public /* bridge */ /* synthetic */ boolean isChannelNameEqualsTo(String str) {
        return super.isChannelNameEqualsTo(str);
    }

    /* JADX INFO: renamed from: isMultiLanguage, reason: from getter */
    public boolean getIsMultiLanguage() {
        return this.isMultiLanguage;
    }

    /* synthetic */ OrionCouchbaseChannel(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
