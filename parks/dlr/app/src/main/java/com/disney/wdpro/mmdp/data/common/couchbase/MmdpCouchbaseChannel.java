package com.disney.wdpro.mmdp.data.common.couchbase;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000ej\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpCouchbaseChannel;", "Lcom/disney/wdpro/dash/couchbase/i;", "", "", "completeName", "", "isMultiLanguage", "partialName", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getCompleteName", "()Z", "Ljava/lang/String;", "Z", "MMDP_WDW", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public enum MmdpCouchbaseChannel implements i {
    MMDP_WDW("wdw.digital-pass.1_0", true, "wdw.digital-pass");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String completeName;
    private final boolean isMultiLanguage;

    @NotNull
    private final String partialName;

    MmdpCouchbaseChannel(String str, boolean z, String str2) {
        this.completeName = str;
        this.isMultiLanguage = z;
        this.partialName = str2;
    }

    @NotNull
    public static EnumEntries<MmdpCouchbaseChannel> getEntries() {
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
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getPartialName() {
        return this.partialName;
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

    /* synthetic */ MmdpCouchbaseChannel(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, str2);
    }
}
