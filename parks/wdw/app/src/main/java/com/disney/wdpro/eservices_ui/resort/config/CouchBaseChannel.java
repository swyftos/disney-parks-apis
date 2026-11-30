package com.disney.wdpro.eservices_ui.resort.config;

import com.disney.wdpro.dash.couchbase.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/config/CouchBaseChannel;", "Lcom/disney/wdpro/dash/couchbase/i;", "", "oppName", "oppCompleteName", "", "oppIsMultiLanguage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getCompleteName", "isMultiLanguage", "()Z", "Ljava/lang/String;", "Z", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CouchBaseChannel implements i {

    @NotNull
    private final String oppCompleteName;
    private final boolean oppIsMultiLanguage;

    @NotNull
    private final String oppName;

    public CouchBaseChannel(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "oppName");
        Intrinsics.checkNotNullParameter(str2, "oppCompleteName");
        this.oppName = str;
        this.oppCompleteName = str2;
        this.oppIsMultiLanguage = z;
    }

    public /* bridge */ /* synthetic */ i.a getBaseName() {
        return super.getBaseName();
    }

    @NotNull
    /* JADX INFO: renamed from: getCompleteName, reason: from getter */
    public String getOppCompleteName() {
        return this.oppCompleteName;
    }

    @NotNull
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getOppName() {
        return this.oppName;
    }

    public /* bridge */ /* synthetic */ String getSimplifiedName() {
        return super.getSimplifiedName();
    }

    public /* bridge */ /* synthetic */ boolean isChannelNameEqualsTo(String str) {
        return super.isChannelNameEqualsTo(str);
    }

    /* JADX INFO: renamed from: isMultiLanguage, reason: from getter */
    public boolean getOppIsMultiLanguage() {
        return this.oppIsMultiLanguage;
    }

    public /* synthetic */ CouchBaseChannel(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z);
    }
}
