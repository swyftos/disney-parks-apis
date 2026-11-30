package com.disney.wdpro.support.permissions;

import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u000e\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/support/permissions/o;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/support/permissions/o$a;", "action", "", "d", "(Lcom/disney/wdpro/support/permissions/o$a;)V", "a", "()Lcom/disney/wdpro/support/permissions/o$a;", "", "b", "(Lcom/disney/wdpro/support/permissions/o$a;)Z", "c", "()Z", "Lcom/disney/wdpro/analytics/k;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverrideSettingsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverrideSettingsHelper.kt\ncom/disney/wdpro/support/permissions/OverrideSettingsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class o {

    @NotNull
    public static final String ANALYTICS_ALLOW_MODAL = "tools/onboardtutorial/notificationscustomprompt/allowoverride";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/support/permissions/o$a;", "", "<init>", "(Ljava/lang/String;I)V", "Enable", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        Enable;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    public o(@NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    private final void d(a action) {
        if (action != null) {
            this.analyticsHelper.d(ANALYTICS_ALLOW_MODAL, o.class.getSimpleName(), MapsKt.emptyMap());
        }
    }

    @Nullable
    public final a a() {
        return a.Enable;
    }

    public final boolean b(@NotNull a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        d(action);
        return true;
    }

    public final boolean c() {
        a aVarA = a();
        if (aVarA != null) {
            return b(aVarA);
        }
        return false;
    }
}
