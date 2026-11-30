package com.adobe.marketing.mobile.assurance.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/g;", "", "", "stringValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "Companion", "a", "PROD", "STAGE", "QA", "DEV", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceConstants.kt\ncom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,366:1\n8811#2,2:367\n9071#2,4:369\n*S KotlinDebug\n*F\n+ 1 AssuranceConstants.kt\ncom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment\n*L\n355#1:367,2\n355#1:369,4\n*E\n"})
public enum g {
    PROD("prod"),
    STAGE("stage"),
    QA("qa"),
    DEV("dev");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Map<String, g> lookup;

    @JvmField
    @NotNull
    public final String stringValue;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.assurance.internal.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0081\u0002¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/g$a;", "", "<init>", "()V", "", "stringValue", "Lcom/adobe/marketing/mobile/assurance/internal/g;", "a", "(Ljava/lang/String;)Lcom/adobe/marketing/mobile/assurance/internal/g;", "", "lookup", "Ljava/util/Map;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        public final g a(@NotNull String stringValue) {
            Intrinsics.checkNotNullParameter(stringValue, "stringValue");
            g gVar = (g) g.lookup.get(stringValue);
            return gVar == null ? g.PROD : gVar;
        }

        private Companion() {
        }
    }

    static {
        g[] gVarArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(gVarArrValues.length), 16));
        for (g gVar : gVarArrValues) {
            linkedHashMap.put(gVar.stringValue, gVar);
        }
        lookup = linkedHashMap;
    }

    g(String str) {
        this.stringValue = str;
    }

    @JvmStatic
    @JvmName(name = "get")
    @NotNull
    public static final g get(@NotNull String str) {
        return INSTANCE.a(str);
    }
}
