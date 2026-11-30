package com.disney.wdpro.dash.dash_secure;

import com.disney.wdpro.commercecheckout.ui.utils.PriceUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u001a%\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\b\"\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\b\"\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/i;", "", "prefix", "separator", "b", "(Lcom/disney/wdpro/dash/couchbase/i;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dash/couchbase/i;", "", "NOT_CREATED", "I", "CREATED", "REMOVED", "ERROR", "dash-android_release"}, k = 2, mv = {2, 2, h.NOT_CREATED}, xi = 48)
public final class h {
    private static final int CREATED = 1;
    private static final int ERROR = 3;
    private static final int NOT_CREATED = 0;
    private static final int REMOVED = 2;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/dash/dash_secure/h$a", "Lcom/disney/wdpro/dash/couchbase/i;", "", "getName", "()Ljava/lang/String;", "getCompleteName", "getSimplifiedName", "", "isMultiLanguage", "()Z", "Lcom/disney/wdpro/dash/couchbase/i$a;", "getBaseName", "()Lcom/disney/wdpro/dash/couchbase/i$a;", "dash-android_release"}, k = 1, mv = {2, 2, h.NOT_CREATED}, xi = 48)
    public static final class a implements com.disney.wdpro.dash.couchbase.i {
        final /* synthetic */ String $prefix;
        final /* synthetic */ String $separator;
        final /* synthetic */ com.disney.wdpro.dash.couchbase.i $this_appendPrefixToChannel;

        a(String str, String str2, com.disney.wdpro.dash.couchbase.i iVar) {
            this.$prefix = str;
            this.$separator = str2;
            this.$this_appendPrefixToChannel = iVar;
        }

        @Override // com.disney.wdpro.dash.couchbase.i
        public com.disney.wdpro.dash.couchbase.i.a getBaseName() {
            return this.$this_appendPrefixToChannel.getBaseName();
        }

        @Override // com.disney.wdpro.dash.couchbase.i
        public String getCompleteName() {
            return this.$prefix + this.$separator + this.$this_appendPrefixToChannel.getCompleteName();
        }

        @Override // com.disney.wdpro.dash.couchbase.i
        public String getName() {
            return this.$prefix + this.$separator + this.$this_appendPrefixToChannel.getName();
        }

        @Override // com.disney.wdpro.dash.couchbase.i
        public String getSimplifiedName() {
            String simplifiedName = this.$this_appendPrefixToChannel.getSimplifiedName();
            Intrinsics.checkNotNullExpressionValue(simplifiedName, "getSimplifiedName(...)");
            return simplifiedName;
        }

        @Override // com.disney.wdpro.dash.couchbase.i
        public boolean isMultiLanguage() {
            return this.$this_appendPrefixToChannel.isMultiLanguage();
        }
    }

    @JvmOverloads
    @NotNull
    public static final com.disney.wdpro.dash.couchbase.i a(@NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "prefix");
        return c(iVar, str, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public static final com.disney.wdpro.dash.couchbase.i b(@NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "prefix");
        Intrinsics.checkNotNullParameter(str2, "separator");
        return new a(str, str2, iVar);
    }

    public static /* synthetic */ com.disney.wdpro.dash.couchbase.i c(com.disney.wdpro.dash.couchbase.i iVar, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = PriceUtils.RADIX_POINT;
        }
        return b(iVar, str, str2);
    }
}
