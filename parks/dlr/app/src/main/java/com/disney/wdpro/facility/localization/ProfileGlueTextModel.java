package com.disney.wdpro.facility.localization;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0089\u0001\u0010\r\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\t2Z\u0010\u000e\u001a.\u0012*\b\u0001\u0012&\u0012\u0004\u0012\u00020\n\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\u00110\u00100\u000f\"&\u0012\u0004\u0012\u00020\n\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\u00110\u0010H\u0002¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R4\u0010\b\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facility/localization/ProfileGlueTextModel;", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "strings", "Lcom/disney/wdpro/facility/localization/StringsTextModel;", "<init>", "(Lcom/disney/wdpro/facility/localization/StringsTextModel;)V", "getStrings", "()Lcom/disney/wdpro/facility/localization/StringsTextModel;", "glueTextMap", "", "", "getGlueTextMap", "()Ljava/util/Map;", "mapOfProperties", "providers", "", "Lkotlin/Pair;", "Lkotlin/Function0;", "([Lkotlin/Pair;)Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileGlueTextModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileGlueTextModel.kt\ncom/disney/wdpro/facility/localization/ProfileGlueTextModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,38:1\n8902#2,2:39\n9584#2,4:41\n*S KotlinDebug\n*F\n+ 1 ProfileGlueTextModel.kt\ncom/disney/wdpro/facility/localization/ProfileGlueTextModel\n*L\n24#1:39,2\n24#1:41,4\n*E\n"})
public final /* data */ class ProfileGlueTextModel implements GlueTextDataMap {

    @NotNull
    private final Map<String, Map<String, String>> glueTextMap = mapOfProperties(TuplesKt.to("childAuth", new Function0() { // from class: com.disney.wdpro.facility.localization.a
        public final Object invoke() {
            return ProfileGlueTextModel.glueTextMap$lambda$0(this.a);
        }
    }), TuplesKt.to("fingerprint", new Function0() { // from class: com.disney.wdpro.facility.localization.b
        public final Object invoke() {
            return ProfileGlueTextModel.glueTextMap$lambda$1(this.a);
        }
    }), TuplesKt.to("fnf1", new Function0() { // from class: com.disney.wdpro.facility.localization.c
        public final Object invoke() {
            return ProfileGlueTextModel.glueTextMap$lambda$2(this.a);
        }
    }), TuplesKt.to("fnf2", new Function0() { // from class: com.disney.wdpro.facility.localization.d
        public final Object invoke() {
            return ProfileGlueTextModel.glueTextMap$lambda$3(this.a);
        }
    }), TuplesKt.to("pin", new Function0() { // from class: com.disney.wdpro.facility.localization.e
        public final Object invoke() {
            return ProfileGlueTextModel.glueTextMap$lambda$4(this.a);
        }
    }), TuplesKt.to("profile1", new Function0() { // from class: com.disney.wdpro.facility.localization.f
        public final Object invoke() {
            return ProfileGlueTextModel.glueTextMap$lambda$5(this.a);
        }
    }), TuplesKt.to("profile2", new Function0() { // from class: com.disney.wdpro.facility.localization.g
        public final Object invoke() {
            return ProfileGlueTextModel.glueTextMap$lambda$6(this.a);
        }
    }), TuplesKt.to("profileGlueText", new Function0() { // from class: com.disney.wdpro.facility.localization.h
        public final Object invoke() {
            return ProfileGlueTextModel.glueTextMap$lambda$7(this.a);
        }
    }), TuplesKt.to("qr", new Function0() { // from class: com.disney.wdpro.facility.localization.i
        public final Object invoke() {
            return ProfileGlueTextModel.glueTextMap$lambda$8(this.a);
        }
    }));

    @Nullable
    private final StringsTextModel strings;

    public ProfileGlueTextModel(@Nullable StringsTextModel stringsTextModel) {
        this.strings = stringsTextModel;
    }

    public static /* synthetic */ ProfileGlueTextModel copy$default(ProfileGlueTextModel profileGlueTextModel, StringsTextModel stringsTextModel, int i, Object obj) {
        if ((i & 1) != 0) {
            stringsTextModel = profileGlueTextModel.strings;
        }
        return profileGlueTextModel.copy(stringsTextModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map glueTextMap$lambda$0(ProfileGlueTextModel profileGlueTextModel) {
        StringsTextModel stringsTextModel = profileGlueTextModel.strings;
        if (stringsTextModel != null) {
            return stringsTextModel.getChildAuth();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map glueTextMap$lambda$1(ProfileGlueTextModel profileGlueTextModel) {
        StringsTextModel stringsTextModel = profileGlueTextModel.strings;
        if (stringsTextModel != null) {
            return stringsTextModel.getFingerprint();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map glueTextMap$lambda$2(ProfileGlueTextModel profileGlueTextModel) {
        StringsTextModel stringsTextModel = profileGlueTextModel.strings;
        if (stringsTextModel != null) {
            return stringsTextModel.getFnf1();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map glueTextMap$lambda$3(ProfileGlueTextModel profileGlueTextModel) {
        StringsTextModel stringsTextModel = profileGlueTextModel.strings;
        if (stringsTextModel != null) {
            return stringsTextModel.getFnf2();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map glueTextMap$lambda$4(ProfileGlueTextModel profileGlueTextModel) {
        StringsTextModel stringsTextModel = profileGlueTextModel.strings;
        if (stringsTextModel != null) {
            return stringsTextModel.getPin();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map glueTextMap$lambda$5(ProfileGlueTextModel profileGlueTextModel) {
        StringsTextModel stringsTextModel = profileGlueTextModel.strings;
        if (stringsTextModel != null) {
            return stringsTextModel.getProfile1();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map glueTextMap$lambda$6(ProfileGlueTextModel profileGlueTextModel) {
        StringsTextModel stringsTextModel = profileGlueTextModel.strings;
        if (stringsTextModel != null) {
            return stringsTextModel.getProfile2();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map glueTextMap$lambda$7(ProfileGlueTextModel profileGlueTextModel) {
        StringsTextModel stringsTextModel = profileGlueTextModel.strings;
        if (stringsTextModel != null) {
            return stringsTextModel.getProfileGlueText();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map glueTextMap$lambda$8(ProfileGlueTextModel profileGlueTextModel) {
        StringsTextModel stringsTextModel = profileGlueTextModel.strings;
        if (stringsTextModel != null) {
            return stringsTextModel.getQr();
        }
        return null;
    }

    private final Map<String, Map<String, String>> mapOfProperties(Pair<String, ? extends Function0<? extends Map<String, String>>>... providers) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(providers.length), 16));
        for (Pair<String, ? extends Function0<? extends Map<String, String>>> pair : providers) {
            Pair pair2 = TuplesKt.to(pair.getFirst(), ((Function0) pair.getSecond()).invoke());
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        return linkedHashMap;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StringsTextModel getStrings() {
        return this.strings;
    }

    @NotNull
    public final ProfileGlueTextModel copy(@Nullable StringsTextModel strings) {
        return new ProfileGlueTextModel(strings);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ProfileGlueTextModel) && Intrinsics.areEqual(this.strings, ((ProfileGlueTextModel) other).strings);
    }

    @Override // com.disney.wdpro.facility.localization.GlueTextDataMap
    @NotNull
    public Map<String, Map<String, String>> getGlueTextMap() {
        return this.glueTextMap;
    }

    @Nullable
    public final StringsTextModel getStrings() {
        return this.strings;
    }

    public int hashCode() {
        StringsTextModel stringsTextModel = this.strings;
        if (stringsTextModel == null) {
            return 0;
        }
        return stringsTextModel.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileGlueTextModel(strings=" + this.strings + ")";
    }
}
