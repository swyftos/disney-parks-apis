package com.disney.wdpro.dash.dash_secure;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a%\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lep/i;", "", "prefix", "separator", "b", "(Lep/i;Ljava/lang/String;Ljava/lang/String;)Lep/i;", "dash-android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class e {

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/dash/dash_secure/e$a", "Lep/i;", "", "getName", "()Ljava/lang/String;", "getCompleteName", "getSimplifiedName", "", "isMultiLanguage", "()Z", "Lep/i$a;", "getBaseName", "()Lep/i$a;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ln0.i {
        final /* synthetic */ String $prefix;
        final /* synthetic */ String $separator;
        final /* synthetic */ ln0.i $this_appendPrefixToChannel;

        a(String str, String str2, ln0.i iVar) {
            this.$prefix = str;
            this.$separator = str2;
            this.$this_appendPrefixToChannel = iVar;
        }

        @Override // ln0.i
        public ep.i.a getBaseName() {
            return this.$this_appendPrefixToChannel.getBaseName();
        }

        @Override // ln0.i
        public String getCompleteName() {
            return this.$prefix + this.$separator + this.$this_appendPrefixToChannel.getCompleteName();
        }

        @Override // ln0.i
        public String getName() {
            return this.$prefix + this.$separator + this.$this_appendPrefixToChannel.getName();
        }

        @Override // ln0.i
        public String getSimplifiedName() {
            String simplifiedName = this.$this_appendPrefixToChannel.getSimplifiedName();
            Intrinsics.checkNotNullExpressionValue(simplifiedName, "getSimplifiedName(...)");
            return simplifiedName;
        }

        @Override // ln0.i
        public boolean isMultiLanguage() {
            return this.$this_appendPrefixToChannel.isMultiLanguage();
        }
    }

    @JvmOverloads
    public static final ln0.i a(ln0.i iVar, String str) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "prefix");
        return c(iVar, str, null, 2, null);
    }

    @JvmOverloads
    public static final ln0.i b(ln0.i iVar, String str, String str2) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "prefix");
        Intrinsics.checkNotNullParameter(str2, "separator");
        return new a(str, str2, iVar);
    }

    public static /* synthetic */ ln0.i c(ln0.i iVar, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = ".";
        }
        return b(iVar, str, str2);
    }
}
