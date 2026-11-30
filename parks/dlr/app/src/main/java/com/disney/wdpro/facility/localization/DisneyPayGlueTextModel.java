package com.disney.wdpro.facility.localization;

import com.disney.wdpro.facility.model.LinkTabModule;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BÛ\u0003\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\r\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u000e\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0011\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0013\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0014\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0015\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010-\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u0002H.0\u0003\"\u0004\b\u0000\u0010.2\u001e\u0010/\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H.0100\"\b\u0012\u0004\u0012\u0002H.01¢\u0006\u0002\u00102R#\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R#\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R#\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R#\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R#\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R#\u0010\t\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R#\u0010\n\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R#\u0010\u000b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R#\u0010\f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R#\u0010\r\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R#\u0010\u000e\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R#\u0010\u000f\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R#\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R#\u0010\u0011\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R#\u0010\u0012\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R#\u0010\u0013\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R#\u0010\u0014\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R#\u0010\u0015\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R4\u0010+\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019¨\u00063"}, d2 = {"Lcom/disney/wdpro/facility/localization/DisneyPayGlueTextModel;", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "accessibility", "", "", "addPayment", "alerts", "appliedCardOnFile", LinkTabModule.CAMERA_TAB_KEY, "cardTypes", "common", "drawer", "editPayment", "inlineError", "oneClick", "payment", "paymentMethod", "processCards", "scanner", "storedCard", "wallet", "webview", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getAccessibility", "()Ljava/util/Map;", "getAddPayment", "getAlerts", "getAppliedCardOnFile", "getCamera", "getCardTypes", "getCommon", "getDrawer", "getEditPayment", "getInlineError", "getOneClick", "getPayment", "getPaymentMethod", "getProcessCards", "getScanner", "getStoredCard", "getWallet", "getWebview", "glueTextMap", "getGlueTextMap", "mapOfProperties", "T", "properties", "", "Lkotlin/reflect/KProperty0;", "([Lkotlin/reflect/KProperty0;)Ljava/util/Map;", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyPayGlueTextModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyPayGlueTextModel.kt\ncom/disney/wdpro/facility/localization/DisneyPayGlueTextModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,53:1\n8902#2,2:54\n9584#2,4:56\n*S KotlinDebug\n*F\n+ 1 DisneyPayGlueTextModel.kt\ncom/disney/wdpro/facility/localization/DisneyPayGlueTextModel\n*L\n51#1:54,2\n51#1:56,4\n*E\n"})
public final class DisneyPayGlueTextModel implements GlueTextDataMap {

    @Nullable
    private final Map<String, String> accessibility;

    @Nullable
    private final Map<String, String> addPayment;

    @Nullable
    private final Map<String, String> alerts;

    @Nullable
    private final Map<String, String> appliedCardOnFile;

    @Nullable
    private final Map<String, String> camera;

    @Nullable
    private final Map<String, String> cardTypes;

    @Nullable
    private final Map<String, String> common;

    @Nullable
    private final Map<String, String> drawer;

    @Nullable
    private final Map<String, String> editPayment;

    @NotNull
    private final Map<String, Map<String, String>> glueTextMap = mapOfProperties(new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$1
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getAccessibility();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$2
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getAddPayment();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$3
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getAlerts();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$4
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getAppliedCardOnFile();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$5
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getCamera();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$6
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getCardTypes();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$7
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getCommon();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$8
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getDrawer();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$9
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getEditPayment();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$10
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getInlineError();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$11
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getOneClick();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$12
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getPayment();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$13
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getPaymentMethod();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$14
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getProcessCards();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$15
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getScanner();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$16
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getStoredCard();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$17
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getWallet();
        }
    }, new PropertyReference0Impl(this) { // from class: com.disney.wdpro.facility.localization.DisneyPayGlueTextModel$glueTextMap$18
        public Object get() {
            return ((DisneyPayGlueTextModel) ((CallableReference) this).receiver).getWebview();
        }
    });

    @Nullable
    private final Map<String, String> inlineError;

    @Nullable
    private final Map<String, String> oneClick;

    @Nullable
    private final Map<String, String> payment;

    @Nullable
    private final Map<String, String> paymentMethod;

    @Nullable
    private final Map<String, String> processCards;

    @Nullable
    private final Map<String, String> scanner;

    @Nullable
    private final Map<String, String> storedCard;

    @Nullable
    private final Map<String, String> wallet;

    @Nullable
    private final Map<String, String> webview;

    public DisneyPayGlueTextModel(@Nullable Map<String, String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable Map<String, String> map4, @Nullable Map<String, String> map5, @Nullable Map<String, String> map6, @Nullable Map<String, String> map7, @Nullable Map<String, String> map8, @Nullable Map<String, String> map9, @Nullable Map<String, String> map10, @Nullable Map<String, String> map11, @Nullable Map<String, String> map12, @Nullable Map<String, String> map13, @Nullable Map<String, String> map14, @Nullable Map<String, String> map15, @Nullable Map<String, String> map16, @Nullable Map<String, String> map17, @Nullable Map<String, String> map18) {
        this.accessibility = map;
        this.addPayment = map2;
        this.alerts = map3;
        this.appliedCardOnFile = map4;
        this.camera = map5;
        this.cardTypes = map6;
        this.common = map7;
        this.drawer = map8;
        this.editPayment = map9;
        this.inlineError = map10;
        this.oneClick = map11;
        this.payment = map12;
        this.paymentMethod = map13;
        this.processCards = map14;
        this.scanner = map15;
        this.storedCard = map16;
        this.wallet = map17;
        this.webview = map18;
    }

    @Nullable
    public final Map<String, String> getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final Map<String, String> getAddPayment() {
        return this.addPayment;
    }

    @Nullable
    public final Map<String, String> getAlerts() {
        return this.alerts;
    }

    @Nullable
    public final Map<String, String> getAppliedCardOnFile() {
        return this.appliedCardOnFile;
    }

    @Nullable
    public final Map<String, String> getCamera() {
        return this.camera;
    }

    @Nullable
    public final Map<String, String> getCardTypes() {
        return this.cardTypes;
    }

    @Nullable
    public final Map<String, String> getCommon() {
        return this.common;
    }

    @Nullable
    public final Map<String, String> getDrawer() {
        return this.drawer;
    }

    @Nullable
    public final Map<String, String> getEditPayment() {
        return this.editPayment;
    }

    @Override // com.disney.wdpro.facility.localization.GlueTextDataMap
    @NotNull
    public Map<String, Map<String, String>> getGlueTextMap() {
        return this.glueTextMap;
    }

    @Nullable
    public final Map<String, String> getInlineError() {
        return this.inlineError;
    }

    @Nullable
    public final Map<String, String> getOneClick() {
        return this.oneClick;
    }

    @Nullable
    public final Map<String, String> getPayment() {
        return this.payment;
    }

    @Nullable
    public final Map<String, String> getPaymentMethod() {
        return this.paymentMethod;
    }

    @Nullable
    public final Map<String, String> getProcessCards() {
        return this.processCards;
    }

    @Nullable
    public final Map<String, String> getScanner() {
        return this.scanner;
    }

    @Nullable
    public final Map<String, String> getStoredCard() {
        return this.storedCard;
    }

    @Nullable
    public final Map<String, String> getWallet() {
        return this.wallet;
    }

    @Nullable
    public final Map<String, String> getWebview() {
        return this.webview;
    }

    @NotNull
    public final <T> Map<String, T> mapOfProperties(@NotNull KProperty0<? extends T>... properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(properties.length), 16));
        for (KProperty0<? extends T> kProperty0 : properties) {
            Pair pair = TuplesKt.to(kProperty0.getName(), kProperty0.get());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
