package com.disney.wdpro.commons.repository;

import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.facility.localization.DisneyPayGlueTextModel;
import com.disney.wdpro.facility.localization.GlueTextDataMap;
import com.disney.wdpro.facility.localization.GlueTextModel;
import com.disney.wdpro.facility.localization.PhotoPassGlueTextModel;
import com.disney.wdpro.facility.localization.ProfileGlueTextModel;
import com.disney.wdpro.facility.localization.RateAppGlueTextModel;
import com.disney.wdpro.facility.localization.ResortGlueTextModel;
import java.util.Optional;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.u;
import yn.v;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\f\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u000bR\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0017\u0010\u000bR\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\t\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/commons/repository/b;", "", "Ljava/util/Optional;", "Lyn/v;", "repository", "<init>", "(Ljava/util/Optional;)V", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "experience$delegate", "Lyn/u;", "e", "()Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "experience", "eServices$delegate", "d", "eServices", "dPay$delegate", "c", "dPay", "photoPass$delegate", "f", "photoPass", "profile$delegate", "g", "profile", "rateApp$delegate", "h", "rateApp", "Companion", "a", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    @NotNull
    public static final String DISNEY_PAY_GLUE_TEXT_DOC_ID = "dpay-glue-text";

    @NotNull
    public static final String EXP_GLUE_TEXT_DOC_ID = "exp-glue-text";

    @NotNull
    public static final String E_SERVICES_GLUE_TEXT_DOC_ID = "e-services-glue-text";

    @NotNull
    public static final String PHOTOPASS_GLUE_TEXT_DOC_ID = "photopass-glue-text";

    @NotNull
    public static final String PROFILE_GLUE_TEXT_DOC_ID = "profile-glue-text";

    @NotNull
    public static final String RATE_APP_GLUE_TEXT_DOC_ID = "rate-app-glue-text";

    @Nullable
    private static volatile b instance;

    /* JADX INFO: renamed from: dPay$delegate, reason: from kotlin metadata */
    @NotNull
    private final u dPay;

    /* JADX INFO: renamed from: eServices$delegate, reason: from kotlin metadata */
    @NotNull
    private final u eServices;

    /* JADX INFO: renamed from: experience$delegate, reason: from kotlin metadata */
    @NotNull
    private final u experience;

    /* JADX INFO: renamed from: photoPass$delegate, reason: from kotlin metadata */
    @NotNull
    private final u photoPass;

    /* JADX INFO: renamed from: profile$delegate, reason: from kotlin metadata */
    @NotNull
    private final u profile;

    /* JADX INFO: renamed from: rateApp$delegate, reason: from kotlin metadata */
    @NotNull
    private final u rateApp;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(b.class, "experience", "getExperience()Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", 0)), Reflection.property1(new PropertyReference1Impl(b.class, "eServices", "getEServices()Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", 0)), Reflection.property1(new PropertyReference1Impl(b.class, "dPay", "getDPay()Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", 0)), Reflection.property1(new PropertyReference1Impl(b.class, "photoPass", "getPhotoPass()Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", 0)), Reflection.property1(new PropertyReference1Impl(b.class, "profile", "getProfile()Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", 0)), Reflection.property1(new PropertyReference1Impl(b.class, "rateApp", "getRateApp()Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Function2<Function0<Unit>, Function0<Unit>, AutoCloseable> registrar = new Function2() { // from class: com.disney.wdpro.commons.repository.a
        public final Object invoke(Object obj, Object obj2) {
            return b.i((Function0) obj, (Function0) obj2);
        }
    };

    /* JADX INFO: renamed from: com.disney.wdpro.commons.repository.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0013\u0010\r\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cRX\u0010'\u001aF\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(#\u0012\b\u0012\u00060$j\u0002`%0\u001dj\u0002`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/commons/repository/b$a;", "", "<init>", "()V", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "c", "()Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "experience", "b", "eServices", "a", "dPay", "d", "photoPass", "e", "profile", "f", "rateApp", "", "EXP_GLUE_TEXT_DOC_ID", "Ljava/lang/String;", "E_SERVICES_GLUE_TEXT_DOC_ID", "DISNEY_PAY_GLUE_TEXT_DOC_ID", "PHOTOPASS_GLUE_TEXT_DOC_ID", "PROFILE_GLUE_TEXT_DOC_ID", "RATE_APP_GLUE_TEXT_DOC_ID", "Lcom/disney/wdpro/commons/repository/b;", "instance", "Lcom/disney/wdpro/commons/repository/b;", "Lkotlin/Function2;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "onForeground", "onBackground", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/disney/wdpro/configuration/VisibilityRegistrar;", "registrar", "Lkotlin/jvm/functions/Function2;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final GlueTextDataMap a() {
            b bVar = b.instance;
            if (bVar != null) {
                return bVar.c();
            }
            return null;
        }

        @Nullable
        public final GlueTextDataMap b() {
            b bVar = b.instance;
            if (bVar != null) {
                return bVar.d();
            }
            return null;
        }

        @Nullable
        public final GlueTextDataMap c() {
            b bVar = b.instance;
            if (bVar != null) {
                return bVar.e();
            }
            return null;
        }

        @Nullable
        public final GlueTextDataMap d() {
            b bVar = b.instance;
            if (bVar != null) {
                return bVar.f();
            }
            return null;
        }

        @Nullable
        public final GlueTextDataMap e() {
            b bVar = b.instance;
            if (bVar != null) {
                return bVar.g();
            }
            return null;
        }

        @Nullable
        public final GlueTextDataMap f() {
            b bVar = b.instance;
            if (bVar != null) {
                return bVar.h();
            }
            return null;
        }

        private Companion() {
        }
    }

    @Inject
    public b(@NotNull Optional<v> optional) {
        Intrinsics.checkNotNullParameter(optional, "repository");
        instance = this;
        v vVarOrElse = optional.orElse(null);
        Function2<Function0<Unit>, Function0<Unit>, AutoCloseable> function2 = registrar;
        this.experience = new u(vVarOrElse, EXP_GLUE_TEXT_DOC_ID, GlueTextModel.class, function2);
        this.eServices = new u(optional.orElse(null), E_SERVICES_GLUE_TEXT_DOC_ID, ResortGlueTextModel.class, function2);
        this.dPay = new u(optional.orElse(null), DISNEY_PAY_GLUE_TEXT_DOC_ID, DisneyPayGlueTextModel.class, function2);
        this.photoPass = new u(optional.orElse(null), PHOTOPASS_GLUE_TEXT_DOC_ID, PhotoPassGlueTextModel.class, function2);
        this.profile = new u(optional.orElse(null), PROFILE_GLUE_TEXT_DOC_ID, ProfileGlueTextModel.class, function2);
        this.rateApp = new u(optional.orElse(null), RATE_APP_GLUE_TEXT_DOC_ID, RateAppGlueTextModel.class, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AutoCloseable i(Function0 function0, Function0 function1) {
        Intrinsics.checkNotNullParameter(function0, "onForeground");
        Intrinsics.checkNotNullParameter(function1, "onBackground");
        return com.disney.wdpro.commons.configuration.a.INSTANCE.d(function0, function1);
    }

    @Nullable
    public final GlueTextDataMap c() {
        return this.dPay.u(this, $$delegatedProperties[2]);
    }

    @Nullable
    public final GlueTextDataMap d() {
        return this.eServices.u(this, $$delegatedProperties[1]);
    }

    @Nullable
    public final GlueTextDataMap e() {
        return this.experience.u(this, $$delegatedProperties[0]);
    }

    @Nullable
    public final GlueTextDataMap f() {
        return this.photoPass.u(this, $$delegatedProperties[3]);
    }

    @Nullable
    public final GlueTextDataMap g() {
        return this.profile.u(this, $$delegatedProperties[4]);
    }

    @Nullable
    public final GlueTextDataMap h() {
        return this.rateApp.u(this, $$delegatedProperties[5]);
    }
}
