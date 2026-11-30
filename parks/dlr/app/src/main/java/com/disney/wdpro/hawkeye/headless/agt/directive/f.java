package com.disney.wdpro.hawkeye.headless.agt.directive;

import ct.Gadget;
import ct.HawkeyePeripheralPersonalizedColor;
import dt.HawkeyeAGTAsset;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u001e\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0007\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u001e&'()*+,-./0123456789:;<=>?@ABC¨\u0006D"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/directive/a;", "descriptor", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/a;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/a;", "a", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/a;", "c", "f", "p", "q", "j", "v", "k", "w", "g", "o", "a0", "b0", "b", "d", "l", "x", "e", "s", "r", "m", "d0", "c0", "y", "i", "u", "n", "z", "h", "t", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$c;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$d;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$f;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$g;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$h;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$i;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$j;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$k;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$l;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$m;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$n;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$o;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$q;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$r;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$s;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$t;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$u;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$v;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$w;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$x;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$y;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$z;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$a0;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$b0;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$c0;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$d0;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class f {

    @NotNull
    private final a descriptor;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$a;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "endpointId", "Ljava/lang/String;", "b", "Ldt/b;", "typeOfAsset", "Ldt/b;", "c", "()Ldt/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AbortAssetUpdate extends f {

        @NotNull
        private final String endpointId;

        @NotNull
        private final dt.b typeOfAsset;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getEndpointId() {
            return this.endpointId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final dt.b getTypeOfAsset() {
            return this.typeOfAsset;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AbortAssetUpdate)) {
                return false;
            }
            AbortAssetUpdate abortAssetUpdate = (AbortAssetUpdate) other;
            return Intrinsics.areEqual(this.endpointId, abortAssetUpdate.endpointId) && this.typeOfAsset == abortAssetUpdate.typeOfAsset;
        }

        public int hashCode() {
            return (this.endpointId.hashCode() * 31) + this.typeOfAsset.hashCode();
        }

        @NotNull
        public String toString() {
            return "AbortAssetUpdate(endpointId=" + this.endpointId + ", typeOfAsset=" + this.typeOfAsset + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$a0, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$a0;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "endpointId", "Ldt/b;", "typeOfAsset", "assetSetVersion", "<init>", "(Ljava/lang/String;Ldt/b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "Ldt/b;", "d", "()Ldt/b;", "b", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StartAssetUpdate extends f {

        @NotNull
        private final String assetSetVersion;

        @NotNull
        private final String endpointId;

        @NotNull
        private final dt.b typeOfAsset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartAssetUpdate(@NotNull String str, @NotNull dt.b bVar, @NotNull String str2) {
            super(d.START_ASSET_UPDATE, null);
            Intrinsics.checkNotNullParameter(str, "endpointId");
            Intrinsics.checkNotNullParameter(bVar, "typeOfAsset");
            Intrinsics.checkNotNullParameter(str2, "assetSetVersion");
            this.endpointId = str;
            this.typeOfAsset = bVar;
            this.assetSetVersion = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAssetSetVersion() {
            return this.assetSetVersion;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getEndpointId() {
            return this.endpointId;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final dt.b getTypeOfAsset() {
            return this.typeOfAsset;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartAssetUpdate)) {
                return false;
            }
            StartAssetUpdate startAssetUpdate = (StartAssetUpdate) other;
            return Intrinsics.areEqual(this.endpointId, startAssetUpdate.endpointId) && this.typeOfAsset == startAssetUpdate.typeOfAsset && Intrinsics.areEqual(this.assetSetVersion, startAssetUpdate.assetSetVersion);
        }

        public int hashCode() {
            return (((this.endpointId.hashCode() * 31) + this.typeOfAsset.hashCode()) * 31) + this.assetSetVersion.hashCode();
        }

        @NotNull
        public String toString() {
            return "StartAssetUpdate(endpointId=" + this.endpointId + ", typeOfAsset=" + this.typeOfAsset + ", assetSetVersion=" + this.assetSetVersion + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$b, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$b;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "endpointId", "Ldt/b;", "typeOfAsset", "<init>", "(Ljava/lang/String;Ldt/b;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Ldt/b;", "c", "()Ldt/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ApplyAssetUpdate extends f {

        @NotNull
        private final String endpointId;

        @NotNull
        private final dt.b typeOfAsset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApplyAssetUpdate(@NotNull String str, @NotNull dt.b bVar) {
            super(d.APPLY_ASSET_UPDATE, null);
            Intrinsics.checkNotNullParameter(str, "endpointId");
            Intrinsics.checkNotNullParameter(bVar, "typeOfAsset");
            this.endpointId = str;
            this.typeOfAsset = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getEndpointId() {
            return this.endpointId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final dt.b getTypeOfAsset() {
            return this.typeOfAsset;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ApplyAssetUpdate)) {
                return false;
            }
            ApplyAssetUpdate applyAssetUpdate = (ApplyAssetUpdate) other;
            return Intrinsics.areEqual(this.endpointId, applyAssetUpdate.endpointId) && this.typeOfAsset == applyAssetUpdate.typeOfAsset;
        }

        public int hashCode() {
            return (this.endpointId.hashCode() * 31) + this.typeOfAsset.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApplyAssetUpdate(endpointId=" + this.endpointId + ", typeOfAsset=" + this.typeOfAsset + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$b0, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$b0;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "endpointId", "Ldt/b;", "typeOfAsset", "Ldt/a;", "asset", "<init>", "(Ljava/lang/String;Ldt/b;Ldt/a;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "Ldt/b;", "d", "()Ldt/b;", "Ldt/a;", "b", "()Ldt/a;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UpdateAsset extends f {

        @NotNull
        private final HawkeyeAGTAsset asset;

        @NotNull
        private final String endpointId;

        @NotNull
        private final dt.b typeOfAsset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateAsset(@NotNull String str, @NotNull dt.b bVar, @NotNull HawkeyeAGTAsset hawkeyeAGTAsset) {
            super(d.UPDATE_ASSET, null);
            Intrinsics.checkNotNullParameter(str, "endpointId");
            Intrinsics.checkNotNullParameter(bVar, "typeOfAsset");
            Intrinsics.checkNotNullParameter(hawkeyeAGTAsset, "asset");
            this.endpointId = str;
            this.typeOfAsset = bVar;
            this.asset = hawkeyeAGTAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeAGTAsset getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getEndpointId() {
            return this.endpointId;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final dt.b getTypeOfAsset() {
            return this.typeOfAsset;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateAsset)) {
                return false;
            }
            UpdateAsset updateAsset = (UpdateAsset) other;
            return Intrinsics.areEqual(this.endpointId, updateAsset.endpointId) && this.typeOfAsset == updateAsset.typeOfAsset && Intrinsics.areEqual(this.asset, updateAsset.asset);
        }

        public int hashCode() {
            return (((this.endpointId.hashCode() * 31) + this.typeOfAsset.hashCode()) * 31) + this.asset.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateAsset(endpointId=" + this.endpointId + ", typeOfAsset=" + this.typeOfAsset + ", asset=" + this.asset + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$c;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends f {

        @NotNull
        public static final c INSTANCE = new c();

        private c() {
            super(b.DISCOVERY, null);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$c0, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$c0;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WasCompletedInteractive extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WasCompletedInteractive) && Intrinsics.areEqual(this.gadget, ((WasCompletedInteractive) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "WasCompletedInteractive(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$d, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$d;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "endpointId", "Ldt/b;", "typeOfAsset", "<init>", "(Ljava/lang/String;Ldt/b;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Ldt/b;", "c", "()Ldt/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetAssetVersion extends f {

        @NotNull
        private final String endpointId;

        @NotNull
        private final dt.b typeOfAsset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetAssetVersion(@NotNull String str, @NotNull dt.b bVar) {
            super(d.GET_ASSET_VERSION, null);
            Intrinsics.checkNotNullParameter(str, "endpointId");
            Intrinsics.checkNotNullParameter(bVar, "typeOfAsset");
            this.endpointId = str;
            this.typeOfAsset = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getEndpointId() {
            return this.endpointId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final dt.b getTypeOfAsset() {
            return this.typeOfAsset;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetAssetVersion)) {
                return false;
            }
            GetAssetVersion getAssetVersion = (GetAssetVersion) other;
            return Intrinsics.areEqual(this.endpointId, getAssetVersion.endpointId) && this.typeOfAsset == getAssetVersion.typeOfAsset;
        }

        public int hashCode() {
            return (this.endpointId.hashCode() * 31) + this.typeOfAsset.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetAssetVersion(endpointId=" + this.endpointId + ", typeOfAsset=" + this.typeOfAsset + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$d0, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$d0;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class WasPromptedInteractive extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WasPromptedInteractive) && Intrinsics.areEqual(this.gadget, ((WasPromptedInteractive) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "WasPromptedInteractive(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$e, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$e;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetBLETokenStatus extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetBLETokenStatus) && Intrinsics.areEqual(this.gadget, ((GetBLETokenStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetBLETokenStatus(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$f, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$f;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", "<init>", "(Lct/b;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetBatteryStatus extends f {

        @NotNull
        private final Gadget gadget;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetBatteryStatus(@NotNull Gadget gadget) {
            super(d.GET_BATTERY_STATUS, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetBatteryStatus) && Intrinsics.areEqual(this.gadget, ((GetBatteryStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetBatteryStatus(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$g, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$g;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", "<init>", "(Lct/b;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetDeviceStatus extends f {

        @NotNull
        private final Gadget gadget;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GetDeviceStatus(@NotNull Gadget gadget) {
            super(d.GET_DEVICE_STATUS, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetDeviceStatus) && Intrinsics.areEqual(this.gadget, ((GetDeviceStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetDeviceStatus(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$h, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$h;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetDisableLEDsStatus extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetDisableLEDsStatus) && Intrinsics.areEqual(this.gadget, ((GetDisableLEDsStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetDisableLEDsStatus(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$i, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$i;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetGestureAccessibilityStatus extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetGestureAccessibilityStatus) && Intrinsics.areEqual(this.gadget, ((GetGestureAccessibilityStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetGestureAccessibilityStatus(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$j, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$j;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetHapticStatus extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetHapticStatus) && Intrinsics.areEqual(this.gadget, ((GetHapticStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetHapticStatus(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$k, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$k;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetInParkExperiences extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetInParkExperiences) && Intrinsics.areEqual(this.gadget, ((GetInParkExperiences) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetInParkExperiences(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$l, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$l;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetPartyId extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetPartyId) && Intrinsics.areEqual(this.gadget, ((GetPartyId) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetPartyId(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$m, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$m;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetPersonalizedColor extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetPersonalizedColor) && Intrinsics.areEqual(this.gadget, ((GetPersonalizedColor) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetPersonalizedColor(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$n, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$n;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GetReducedBrightnessStatus extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GetReducedBrightnessStatus) && Intrinsics.areEqual(this.gadget, ((GetReducedBrightnessStatus) other).gadget);
        }

        public int hashCode() {
            return this.gadget.hashCode();
        }

        @NotNull
        public String toString() {
            return "GetReducedBrightnessStatus(gadget=" + this.gadget + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$o, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$o;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", StringUtils.EMPTY, "disableGestures", "<init>", "(Lct/b;Z)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "c", "()Lct/b;", "Z", "b", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ListenForGestures extends f {
        private final boolean disableGestures;

        @NotNull
        private final Gadget gadget;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ListenForGestures(@NotNull Gadget gadget, boolean z) {
            super(d.GESTURE_LISTEN, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.disableGestures = z;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDisableGestures() {
            return this.disableGestures;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListenForGestures)) {
                return false;
            }
            ListenForGestures listenForGestures = (ListenForGestures) other;
            return Intrinsics.areEqual(this.gadget, listenForGestures.gadget) && this.disableGestures == listenForGestures.disableGestures;
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + Boolean.hashCode(this.disableGestures);
        }

        @NotNull
        public String toString() {
            return "ListenForGestures(gadget=" + this.gadget + ", disableGestures=" + this.disableGestures + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$q, reason: from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0015R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b$\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b%\u0010\u0015R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b&\u0010\u0015¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$q;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$c;", "animationType", StringUtils.EMPTY, "animationData", StringUtils.EMPTY, "offsetInMilliseconds", "layer", "loop", "afterglowTimeoutMs", "<init>", "(Lct/b;Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$c;[BIIII)V", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "Lct/b;", "e", "()Lct/b;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$c;", "d", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$c;", "[B", "c", "()[B", "I", "h", "f", "g", "b", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PlayCustomAnimation extends f {
        private final int afterglowTimeoutMs;

        @NotNull
        private final byte[] animationData;

        @NotNull
        private final PlayAnimation.c animationType;

        @NotNull
        private final Gadget gadget;
        private final int layer;
        private final int loop;
        private final int offsetInMilliseconds;

        public /* synthetic */ PlayCustomAnimation(Gadget gadget, PlayAnimation.c cVar, byte[] bArr, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(gadget, cVar, bArr, i, i2, i3, (i5 & 64) != 0 ? 0 : i4);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getAfterglowTimeoutMs() {
            return this.afterglowTimeoutMs;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final byte[] getAnimationData() {
            return this.animationData;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final PlayAnimation.c getAnimationType() {
            return this.animationType;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(PlayCustomAnimation.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective.PlayCustomAnimation");
            PlayCustomAnimation playCustomAnimation = (PlayCustomAnimation) other;
            return Intrinsics.areEqual(this.gadget, playCustomAnimation.gadget) && this.animationType == playCustomAnimation.animationType && Arrays.equals(this.animationData, playCustomAnimation.animationData) && this.offsetInMilliseconds == playCustomAnimation.offsetInMilliseconds && this.layer == playCustomAnimation.layer && this.loop == playCustomAnimation.loop && this.afterglowTimeoutMs == playCustomAnimation.afterglowTimeoutMs;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getLayer() {
            return this.layer;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getLoop() {
            return this.loop;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getOffsetInMilliseconds() {
            return this.offsetInMilliseconds;
        }

        public int hashCode() {
            return (((((((((((this.gadget.hashCode() * 31) + this.animationType.hashCode()) * 31) + Arrays.hashCode(this.animationData)) * 31) + this.offsetInMilliseconds) * 31) + this.layer) * 31) + this.loop) * 31) + Integer.hashCode(this.afterglowTimeoutMs);
        }

        @NotNull
        public String toString() {
            return "PlayCustomAnimation(gadget=" + this.gadget + ", animationType=" + this.animationType + ", animationData=" + Arrays.toString(this.animationData) + ", offsetInMilliseconds=" + this.offsetInMilliseconds + ", layer=" + this.layer + ", loop=" + this.loop + ", afterglowTimeoutMs=" + this.afterglowTimeoutMs + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PlayCustomAnimation(@NotNull Gadget gadget, @NotNull PlayAnimation.c cVar, @NotNull byte[] bArr, int i, int i2, int i3, int i4) {
            super(d.PLAY_CUSTOM_ANIMATION, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            Intrinsics.checkNotNullParameter(cVar, "animationType");
            Intrinsics.checkNotNullParameter(bArr, "animationData");
            this.gadget = gadget;
            this.animationType = cVar;
            this.animationData = bArr;
            this.offsetInMilliseconds = i;
            this.layer = i2;
            this.loop = i3;
            this.afterglowTimeoutMs = i4;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$r, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$r;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "c", "()Lct/b;", "beacon", "Ljava/lang/String;", "b", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SendDBeacon extends f {

        @NotNull
        private final String beacon;

        @NotNull
        private final Gadget gadget;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getBeacon() {
            return this.beacon;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SendDBeacon)) {
                return false;
            }
            SendDBeacon sendDBeacon = (SendDBeacon) other;
            return Intrinsics.areEqual(this.gadget, sendDBeacon.gadget) && Intrinsics.areEqual(this.beacon, sendDBeacon.beacon);
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + this.beacon.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendDBeacon(gadget=" + this.gadget + ", beacon=" + this.beacon + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$s, reason: from toString */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$s;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", StringUtils.EMPTY, "tokens", "Ljava/util/List;", "c", "()Ljava/util/List;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SetBLETokens extends f {

        @NotNull
        private final Gadget gadget;

        @NotNull
        private final List<String> tokens;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        @NotNull
        public final List<String> c() {
            return this.tokens;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetBLETokens)) {
                return false;
            }
            SetBLETokens setBLETokens = (SetBLETokens) other;
            return Intrinsics.areEqual(this.gadget, setBLETokens.gadget) && Intrinsics.areEqual(this.tokens, setBLETokens.tokens);
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + this.tokens.hashCode();
        }

        @NotNull
        public String toString() {
            return "SetBLETokens(gadget=" + this.gadget + ", tokens=" + this.tokens + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$t, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$t;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", StringUtils.EMPTY, "disableLeds", "<init>", "(Lct/b;Z)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "c", "()Lct/b;", "Z", "b", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SetDisableLEDs extends f {
        private final boolean disableLeds;

        @NotNull
        private final Gadget gadget;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetDisableLEDs(@NotNull Gadget gadget, boolean z) {
            super(d.SET_DISABLE_LEDS, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.disableLeds = z;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDisableLeds() {
            return this.disableLeds;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetDisableLEDs)) {
                return false;
            }
            SetDisableLEDs setDisableLEDs = (SetDisableLEDs) other;
            return Intrinsics.areEqual(this.gadget, setDisableLEDs.gadget) && this.disableLeds == setDisableLEDs.disableLeds;
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + Boolean.hashCode(this.disableLeds);
        }

        @NotNull
        public String toString() {
            return "SetDisableLEDs(gadget=" + this.gadget + ", disableLeds=" + this.disableLeds + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$u, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$u;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", StringUtils.EMPTY, "isEnabled", "<init>", "(Lct/b;Z)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "b", "()Lct/b;", "Z", "c", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SetGestureAccessibility extends f {

        @NotNull
        private final Gadget gadget;
        private final boolean isEnabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetGestureAccessibility(@NotNull Gadget gadget, boolean z) {
            super(d.SET_GESTURE_ACCESSIBILITY_ENABLED, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.isEnabled = z;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetGestureAccessibility)) {
                return false;
            }
            SetGestureAccessibility setGestureAccessibility = (SetGestureAccessibility) other;
            return Intrinsics.areEqual(this.gadget, setGestureAccessibility.gadget) && this.isEnabled == setGestureAccessibility.isEnabled;
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + Boolean.hashCode(this.isEnabled);
        }

        @NotNull
        public String toString() {
            return "SetGestureAccessibility(gadget=" + this.gadget + ", isEnabled=" + this.isEnabled + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$v, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$v;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", StringUtils.EMPTY, "enabled", "<init>", "(Lct/b;Z)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "c", "()Lct/b;", "Z", "b", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SetHapticsStatus extends f {
        private final boolean enabled;

        @NotNull
        private final Gadget gadget;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetHapticsStatus(@NotNull Gadget gadget, boolean z) {
            super(d.SET_HAPTIC_STATUS, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.enabled = z;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetHapticsStatus)) {
                return false;
            }
            SetHapticsStatus setHapticsStatus = (SetHapticsStatus) other;
            return Intrinsics.areEqual(this.gadget, setHapticsStatus.gadget) && this.enabled == setHapticsStatus.enabled;
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + Boolean.hashCode(this.enabled);
        }

        @NotNull
        public String toString() {
            return "SetHapticsStatus(gadget=" + this.gadget + ", enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$w, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$w;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", StringUtils.EMPTY, "enabled", "<init>", "(Lct/b;Z)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "c", "()Lct/b;", "Z", "b", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SetInParkExperiences extends f {
        private final boolean enabled;

        @NotNull
        private final Gadget gadget;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetInParkExperiences(@NotNull Gadget gadget, boolean z) {
            super(d.SET_IN_PARK_EXPERIENCES, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.enabled = z;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetInParkExperiences)) {
                return false;
            }
            SetInParkExperiences setInParkExperiences = (SetInParkExperiences) other;
            return Intrinsics.areEqual(this.gadget, setInParkExperiences.gadget) && this.enabled == setInParkExperiences.enabled;
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + Boolean.hashCode(this.enabled);
        }

        @NotNull
        public String toString() {
            return "SetInParkExperiences(gadget=" + this.gadget + ", enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$x, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$x;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "gadget", "Lct/b;", "b", "()Lct/b;", "partyId", "I", "c", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SetPartyId extends f {

        @NotNull
        private final Gadget gadget;
        private final int partyId;

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getPartyId() {
            return this.partyId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetPartyId)) {
                return false;
            }
            SetPartyId setPartyId = (SetPartyId) other;
            return Intrinsics.areEqual(this.gadget, setPartyId.gadget) && this.partyId == setPartyId.partyId;
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + Integer.hashCode(this.partyId);
        }

        @NotNull
        public String toString() {
            return "SetPartyId(gadget=" + this.gadget + ", partyId=" + this.partyId + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$y, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$y;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", "Lct/g;", "colors", "<init>", "(Lct/b;Lct/g;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "c", "()Lct/b;", "Lct/g;", "b", "()Lct/g;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SetPersonalizedColor extends f {

        @NotNull
        private final HawkeyePeripheralPersonalizedColor colors;

        @NotNull
        private final Gadget gadget;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetPersonalizedColor(@NotNull Gadget gadget, @NotNull HawkeyePeripheralPersonalizedColor hawkeyePeripheralPersonalizedColor) {
            super(d.SET_PERSONALIZED_COLOR, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            Intrinsics.checkNotNullParameter(hawkeyePeripheralPersonalizedColor, "colors");
            this.gadget = gadget;
            this.colors = hawkeyePeripheralPersonalizedColor;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyePeripheralPersonalizedColor getColors() {
            return this.colors;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetPersonalizedColor)) {
                return false;
            }
            SetPersonalizedColor setPersonalizedColor = (SetPersonalizedColor) other;
            return Intrinsics.areEqual(this.gadget, setPersonalizedColor.gadget) && Intrinsics.areEqual(this.colors, setPersonalizedColor.colors);
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + this.colors.hashCode();
        }

        @NotNull
        public String toString() {
            return "SetPersonalizedColor(gadget=" + this.gadget + ", colors=" + this.colors + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$z, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$z;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", StringUtils.EMPTY, "isEnabled", "<init>", "(Lct/b;Z)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "b", "()Lct/b;", "Z", "c", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SetReducedBrightnessEnabled extends f {

        @NotNull
        private final Gadget gadget;
        private final boolean isEnabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetReducedBrightnessEnabled(@NotNull Gadget gadget, boolean z) {
            super(d.SET_REDUCED_BRIGHTNESS_ENABLED, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            this.gadget = gadget;
            this.isEnabled = z;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetReducedBrightnessEnabled)) {
                return false;
            }
            SetReducedBrightnessEnabled setReducedBrightnessEnabled = (SetReducedBrightnessEnabled) other;
            return Intrinsics.areEqual(this.gadget, setReducedBrightnessEnabled.gadget) && this.isEnabled == setReducedBrightnessEnabled.isEnabled;
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + Boolean.hashCode(this.isEnabled);
        }

        @NotNull
        public String toString() {
            return "SetReducedBrightnessEnabled(gadget=" + this.gadget + ", isEnabled=" + this.isEnabled + ")";
        }
    }

    public /* synthetic */ f(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getDescriptor() {
        return this.descriptor;
    }

    private f(a aVar) {
        this.descriptor = aVar;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$p, reason: from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001a\u0018\u0015B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "Lct/b;", "gadget", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$a;", "animations", "<init>", "(Lct/b;Ljava/util/List;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lct/b;", "c", "()Lct/b;", "Ljava/util/List;", "b", "()Ljava/util/List;", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PlayAnimation extends f {

        @NotNull
        private final List<a> animations;

        @NotNull
        private final Gadget gadget;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$p$b */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$b;", StringUtils.EMPTY, StringUtils.EMPTY, "value", "<init>", "(I)V", "I", "b", "()I", "Companion", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            @NotNull
            private static final IntRange VALID_ANIMATION_ID_RANGE = new IntRange(0, 127);
            private final int value;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$p$b$a, reason: from kotlin metadata */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$b$a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "id", "Lwt/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$b;", "a", "(I)Lwt/a;", "Lkotlin/ranges/IntRange;", "VALID_ANIMATION_ID_RANGE", "Lkotlin/ranges/IntRange;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final wt.a<b> a(int id) {
                    if (!b.VALID_ANIMATION_ID_RANGE.contains(id)) {
                        new wt.a.Failure(new IllegalArgumentException(id + " is not in " + b.VALID_ANIMATION_ID_RANGE));
                    }
                    return new wt.a.Success(new b(id, null));
                }

                private Companion() {
                }
            }

            public /* synthetic */ b(int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(i);
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getValue() {
                return this.value;
            }

            private b(int i) {
                this.value = i;
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$p$c */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$c;", StringUtils.EMPTY, StringUtils.EMPTY, "type", "<init>", "(Ljava/lang/String;II)V", "I", "getType", "()I", "LED", "HAPTICS", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum c {
            LED(0),
            HAPTICS(1);

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
            private final int type;

            c(int i) {
                this.type = i;
            }

            @NotNull
            public static EnumEntries<c> getEntries() {
                return $ENTRIES;
            }

            public final int getType() {
                return this.type;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PlayAnimation(@NotNull Gadget gadget, @NotNull List<a> list) {
            super(d.PLAY_ANIMATION_BY_ID, null);
            Intrinsics.checkNotNullParameter(gadget, "gadget");
            Intrinsics.checkNotNullParameter(list, "animations");
            this.gadget = gadget;
            this.animations = list;
        }

        @NotNull
        public final List<a> b() {
            return this.animations;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Gadget getGadget() {
            return this.gadget;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlayAnimation)) {
                return false;
            }
            PlayAnimation playAnimation = (PlayAnimation) other;
            return Intrinsics.areEqual(this.gadget, playAnimation.gadget) && Intrinsics.areEqual(this.animations, playAnimation.animations);
        }

        public int hashCode() {
            return (this.gadget.hashCode() * 31) + this.animations.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlayAnimation(gadget=" + this.gadget + ", animations=" + this.animations + ")";
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.f$p$a */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$a;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$c;", "animationType", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$b;", "id", StringUtils.EMPTY, "offsetInMilliseconds", "layer", "loop", "afterglowTimeoutMs", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$c;Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$b;IIII)V", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$c;", "b", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$c;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$b;", "c", "()Lcom/disney/wdpro/hawkeye/headless/agt/directive/f$p$b;", "I", "f", "()I", "d", "e", "a", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a {
            private final int afterglowTimeoutMs;

            @NotNull
            private final c animationType;

            @NotNull
            private final b id;
            private final int layer;
            private final int loop;
            private final int offsetInMilliseconds;

            public a(@NotNull c cVar, @NotNull b bVar, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(cVar, "animationType");
                Intrinsics.checkNotNullParameter(bVar, "id");
                this.animationType = cVar;
                this.id = bVar;
                this.offsetInMilliseconds = i;
                this.layer = i2;
                this.loop = i3;
                this.afterglowTimeoutMs = i4;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getAfterglowTimeoutMs() {
                return this.afterglowTimeoutMs;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final c getAnimationType() {
                return this.animationType;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final b getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final int getLayer() {
                return this.layer;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final int getLoop() {
                return this.loop;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final int getOffsetInMilliseconds() {
                return this.offsetInMilliseconds;
            }

            public /* synthetic */ a(c cVar, b bVar, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
                this(cVar, bVar, (i5 & 4) != 0 ? 0 : i, (i5 & 8) != 0 ? 1 : i2, (i5 & 16) != 0 ? 1 : i3, (i5 & 32) != 0 ? 0 : i4);
            }
        }
    }
}
