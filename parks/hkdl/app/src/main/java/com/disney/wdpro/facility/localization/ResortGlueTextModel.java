package com.disney.wdpro.facility.localization;

import com.google.android.gms.vision.barcode.Barcode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0002\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\r\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u000e\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u0002H\"0\u0003\"\u0004\b\u0000\u0010\"2\u001e\u0010#\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\"0%0$\"\b\u0012\u0004\u0012\u0002H\"0%¢\u0006\u0002\u0010&J\u001b\u0010'\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010(\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010)\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010*\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010+\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010,\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010-\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010.\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010/\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u00100\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u00101\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u00102\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003JÙ\u0002\u00103\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0004HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R#\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R#\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R#\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R#\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R#\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R#\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R#\u0010\f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R#\u0010\r\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R#\u0010\u000e\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R#\u0010\u000f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R4\u0010\u001f\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u0006;"}, d2 = {"Lcom/disney/wdpro/facility/localization/ResortGlueTextModel;", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "checkoutCTA", "", "", "commons", "digitalKey", "dine", "dineHistory", "directToRoom", "error", "folio", "mbReminder", "multiRoom", "oLCI", "reservation", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getCheckoutCTA", "()Ljava/util/Map;", "getCommons", "getDigitalKey", "getDine", "getDineHistory", "getDirectToRoom", "getError", "getFolio", "getMbReminder", "getMultiRoom", "getOLCI", "getReservation", "glueTextMap", "getGlueTextMap", "mapOfProperties", "T", "properties", "", "Lkotlin/reflect/KProperty0;", "([Lkotlin/reflect/KProperty0;)Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortGlueTextModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortGlueTextModel.kt\ncom/disney/wdpro/facility/localization/ResortGlueTextModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,39:1\n8902#2,2:40\n9584#2,4:42\n*S KotlinDebug\n*F\n+ 1 ResortGlueTextModel.kt\ncom/disney/wdpro/facility/localization/ResortGlueTextModel\n*L\n37#1:40,2\n37#1:42,4\n*E\n"})
public final /* data */ class ResortGlueTextModel implements GlueTextDataMap {
    private final Map<String, String> checkoutCTA;
    private final Map<String, String> commons;
    private final Map<String, String> digitalKey;
    private final Map<String, String> dine;
    private final Map<String, String> dineHistory;
    private final Map<String, String> directToRoom;
    private final Map<String, String> error;
    private final Map<String, String> folio;
    private final Map<String, Map<String, String>> glueTextMap = mapOfProperties(new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$1
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getCheckoutCTA();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$2
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getCommons();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$3
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getDigitalKey();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$4
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getDine();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$5
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getDineHistory();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$6
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getDirectToRoom();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$7
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getError();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$8
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getFolio();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$9
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getMbReminder();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$10
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getMultiRoom();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$11
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getOLCI();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.ResortGlueTextModel$glueTextMap$12
        public Object get() {
            return ((ResortGlueTextModel) ((CallableReference) this).receiver).getReservation();
        }
    });
    private final Map<String, String> mbReminder;
    private final Map<String, String> multiRoom;
    private final Map<String, String> oLCI;
    private final Map<String, String> reservation;

    public ResortGlueTextModel(Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, String> map4, Map<String, String> map5, Map<String, String> map6, Map<String, String> map7, Map<String, String> map8, Map<String, String> map9, Map<String, String> map10, Map<String, String> map11, Map<String, String> map12) {
        this.checkoutCTA = map;
        this.commons = map2;
        this.digitalKey = map3;
        this.dine = map4;
        this.dineHistory = map5;
        this.directToRoom = map6;
        this.error = map7;
        this.folio = map8;
        this.mbReminder = map9;
        this.multiRoom = map10;
        this.oLCI = map11;
        this.reservation = map12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResortGlueTextModel copy$default(ResortGlueTextModel resortGlueTextModel, Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, Map map8, Map map9, Map map10, Map map11, Map map12, int i, Object obj) {
        if ((i & 1) != 0) {
            map = resortGlueTextModel.checkoutCTA;
        }
        if ((i & 2) != 0) {
            map2 = resortGlueTextModel.commons;
        }
        if ((i & 4) != 0) {
            map3 = resortGlueTextModel.digitalKey;
        }
        if ((i & 8) != 0) {
            map4 = resortGlueTextModel.dine;
        }
        if ((i & 16) != 0) {
            map5 = resortGlueTextModel.dineHistory;
        }
        if ((i & 32) != 0) {
            map6 = resortGlueTextModel.directToRoom;
        }
        if ((i & 64) != 0) {
            map7 = resortGlueTextModel.error;
        }
        if ((i & Barcode.ITF) != 0) {
            map8 = resortGlueTextModel.folio;
        }
        if ((i & 256) != 0) {
            map9 = resortGlueTextModel.mbReminder;
        }
        if ((i & Barcode.UPC_A) != 0) {
            map10 = resortGlueTextModel.multiRoom;
        }
        if ((i & Barcode.UPC_E) != 0) {
            map11 = resortGlueTextModel.oLCI;
        }
        if ((i & Barcode.PDF417) != 0) {
            map12 = resortGlueTextModel.reservation;
        }
        Map map13 = map11;
        Map map14 = map12;
        Map map15 = map9;
        Map map16 = map10;
        Map map17 = map7;
        Map map18 = map8;
        Map map19 = map5;
        Map map20 = map6;
        return resortGlueTextModel.copy(map, map2, map3, map4, map19, map20, map17, map18, map15, map16, map13, map14);
    }

    public final Map<String, String> component1() {
        return this.checkoutCTA;
    }

    public final Map<String, String> component10() {
        return this.multiRoom;
    }

    public final Map<String, String> component11() {
        return this.oLCI;
    }

    public final Map<String, String> component12() {
        return this.reservation;
    }

    public final Map<String, String> component2() {
        return this.commons;
    }

    public final Map<String, String> component3() {
        return this.digitalKey;
    }

    public final Map<String, String> component4() {
        return this.dine;
    }

    public final Map<String, String> component5() {
        return this.dineHistory;
    }

    public final Map<String, String> component6() {
        return this.directToRoom;
    }

    public final Map<String, String> component7() {
        return this.error;
    }

    public final Map<String, String> component8() {
        return this.folio;
    }

    public final Map<String, String> component9() {
        return this.mbReminder;
    }

    public final ResortGlueTextModel copy(Map<String, String> checkoutCTA, Map<String, String> commons, Map<String, String> digitalKey, Map<String, String> dine, Map<String, String> dineHistory, Map<String, String> directToRoom, Map<String, String> error, Map<String, String> folio, Map<String, String> mbReminder, Map<String, String> multiRoom, Map<String, String> oLCI, Map<String, String> reservation) {
        return new ResortGlueTextModel(checkoutCTA, commons, digitalKey, dine, dineHistory, directToRoom, error, folio, mbReminder, multiRoom, oLCI, reservation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortGlueTextModel)) {
            return false;
        }
        ResortGlueTextModel resortGlueTextModel = (ResortGlueTextModel) other;
        return Intrinsics.areEqual(this.checkoutCTA, resortGlueTextModel.checkoutCTA) && Intrinsics.areEqual(this.commons, resortGlueTextModel.commons) && Intrinsics.areEqual(this.digitalKey, resortGlueTextModel.digitalKey) && Intrinsics.areEqual(this.dine, resortGlueTextModel.dine) && Intrinsics.areEqual(this.dineHistory, resortGlueTextModel.dineHistory) && Intrinsics.areEqual(this.directToRoom, resortGlueTextModel.directToRoom) && Intrinsics.areEqual(this.error, resortGlueTextModel.error) && Intrinsics.areEqual(this.folio, resortGlueTextModel.folio) && Intrinsics.areEqual(this.mbReminder, resortGlueTextModel.mbReminder) && Intrinsics.areEqual(this.multiRoom, resortGlueTextModel.multiRoom) && Intrinsics.areEqual(this.oLCI, resortGlueTextModel.oLCI) && Intrinsics.areEqual(this.reservation, resortGlueTextModel.reservation);
    }

    public final Map<String, String> getCheckoutCTA() {
        return this.checkoutCTA;
    }

    public final Map<String, String> getCommons() {
        return this.commons;
    }

    public final Map<String, String> getDigitalKey() {
        return this.digitalKey;
    }

    public final Map<String, String> getDine() {
        return this.dine;
    }

    public final Map<String, String> getDineHistory() {
        return this.dineHistory;
    }

    public final Map<String, String> getDirectToRoom() {
        return this.directToRoom;
    }

    public final Map<String, String> getError() {
        return this.error;
    }

    public final Map<String, String> getFolio() {
        return this.folio;
    }

    @Override // com.disney.wdpro.facility.localization.GlueTextDataMap
    public Map<String, Map<String, String>> getGlueTextMap() {
        return this.glueTextMap;
    }

    public final Map<String, String> getMbReminder() {
        return this.mbReminder;
    }

    public final Map<String, String> getMultiRoom() {
        return this.multiRoom;
    }

    public final Map<String, String> getOLCI() {
        return this.oLCI;
    }

    public final Map<String, String> getReservation() {
        return this.reservation;
    }

    public int hashCode() {
        Map<String, String> map = this.checkoutCTA;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.commons;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.digitalKey;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, String> map4 = this.dine;
        int iHashCode4 = (iHashCode3 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<String, String> map5 = this.dineHistory;
        int iHashCode5 = (iHashCode4 + (map5 == null ? 0 : map5.hashCode())) * 31;
        Map<String, String> map6 = this.directToRoom;
        int iHashCode6 = (iHashCode5 + (map6 == null ? 0 : map6.hashCode())) * 31;
        Map<String, String> map7 = this.error;
        int iHashCode7 = (iHashCode6 + (map7 == null ? 0 : map7.hashCode())) * 31;
        Map<String, String> map8 = this.folio;
        int iHashCode8 = (iHashCode7 + (map8 == null ? 0 : map8.hashCode())) * 31;
        Map<String, String> map9 = this.mbReminder;
        int iHashCode9 = (iHashCode8 + (map9 == null ? 0 : map9.hashCode())) * 31;
        Map<String, String> map10 = this.multiRoom;
        int iHashCode10 = (iHashCode9 + (map10 == null ? 0 : map10.hashCode())) * 31;
        Map<String, String> map11 = this.oLCI;
        int iHashCode11 = (iHashCode10 + (map11 == null ? 0 : map11.hashCode())) * 31;
        Map<String, String> map12 = this.reservation;
        return iHashCode11 + (map12 != null ? map12.hashCode() : 0);
    }

    public final <T> Map<String, T> mapOfProperties(KProperty0<? extends T>... properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(properties.length), 16));
        for (KProperty0<? extends T> kProperty0 : properties) {
            Pair pair = TuplesKt.to(kProperty0.getName(), kProperty0.get());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public String toString() {
        return "ResortGlueTextModel(checkoutCTA=" + this.checkoutCTA + ", commons=" + this.commons + ", digitalKey=" + this.digitalKey + ", dine=" + this.dine + ", dineHistory=" + this.dineHistory + ", directToRoom=" + this.directToRoom + ", error=" + this.error + ", folio=" + this.folio + ", mbReminder=" + this.mbReminder + ", multiRoom=" + this.multiRoom + ", oLCI=" + this.oLCI + ", reservation=" + this.reservation + ")";
    }
}
