package com.disney.wdpro.photopass.services.utils;

import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import com.google.ar.core.ImageMetadata;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020!J\u000e\u0010&\u001a\u00020#2\u0006\u0010%\u001a\u00020!J\u000e\u0010'\u001a\u00020#2\u0006\u0010%\u001a\u00020!J\u000e\u0010(\u001a\u00020#2\u0006\u0010%\u001a\u00020!J\u000e\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020#J\u000e\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020!J\u000e\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0015\u0010\u000fR\u001b\u0010\u0017\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0018\u0010\u000fR\u001b\u0010\u001a\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001b\u0010\u000fR\u001b\u0010\u001d\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001e\u0010\u000f¨\u0006/"}, d2 = {"Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "", "config", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "<init>", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;)V", "customAppZoneId", "Ljava/time/ZoneId;", "getCustomAppZoneId", "()Ljava/time/ZoneId;", "customAppZoneId$delegate", "Lkotlin/Lazy;", "inputDateFormatter", "Ljava/time/format/DateTimeFormatter;", "getInputDateFormatter", "()Ljava/time/format/DateTimeFormatter;", "inputDateFormatter$delegate", "displayDateFormatter", "getDisplayDateFormatter", "displayDateFormatter$delegate", "displayDateTimeFormatter", "getDisplayDateTimeFormatter", "displayDateTimeFormatter$delegate", "vpwDisplayDateFormatter", "getVpwDisplayDateFormatter", "vpwDisplayDateFormatter$delegate", "activationDateFormatter", "getActivationDateFormatter", "activationDateFormatter$delegate", "oneClickPurchaseDateFormatter", "getOneClickPurchaseDateFormatter", "oneClickPurchaseDateFormatter$delegate", "applyInputDateFormat", "Ljava/util/Date;", "responseDate", "", "applyDisplayDateFormat", "displayedDate", "applyDisplayDateTimeFormat", "applyVPWDisplayDateFormat", "applyActivationDateFormat", "applyZuluDateFormatFromDisplayString", "displayFormat", "applyZuluStringFormatFromZuluDate", "zuluDate", "applyOneClickPurchaseDate", "purchaseDate", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassFormatHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassFormatHelper.kt\ncom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public final class PhotoPassFormatHelper {

    /* JADX INFO: renamed from: activationDateFormatter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy activationDateFormatter;

    @NotNull
    private final PhotoPassServicesConfig config;

    /* JADX INFO: renamed from: customAppZoneId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy customAppZoneId;

    /* JADX INFO: renamed from: displayDateFormatter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy displayDateFormatter;

    /* JADX INFO: renamed from: displayDateTimeFormatter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy displayDateTimeFormatter;

    /* JADX INFO: renamed from: inputDateFormatter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy inputDateFormatter;

    /* JADX INFO: renamed from: oneClickPurchaseDateFormatter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy oneClickPurchaseDateFormatter;

    /* JADX INFO: renamed from: vpwDisplayDateFormatter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy vpwDisplayDateFormatter;

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoPassPark.values().length];
            try {
                iArr[PhotoPassPark.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPassPark.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public PhotoPassFormatHelper(@NotNull PhotoPassServicesConfig photoPassServicesConfig) {
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "config");
        this.config = photoPassServicesConfig;
        this.customAppZoneId = LazyKt.lazy(new Function0() { // from class: l40.a
            public final Object invoke() {
                return PhotoPassFormatHelper.customAppZoneId_delegate$lambda$0(this.a);
            }
        });
        this.inputDateFormatter = LazyKt.lazy(new Function0() { // from class: l40.b
            public final Object invoke() {
                return PhotoPassFormatHelper.inputDateFormatter_delegate$lambda$0();
            }
        });
        this.displayDateFormatter = LazyKt.lazy(new Function0() { // from class: l40.c
            public final Object invoke() {
                return PhotoPassFormatHelper.displayDateFormatter_delegate$lambda$0(this.a);
            }
        });
        this.displayDateTimeFormatter = LazyKt.lazy(new Function0() { // from class: l40.d
            public final Object invoke() {
                return PhotoPassFormatHelper.displayDateTimeFormatter_delegate$lambda$0(this.a);
            }
        });
        this.vpwDisplayDateFormatter = LazyKt.lazy(new Function0() { // from class: l40.e
            public final Object invoke() {
                return PhotoPassFormatHelper.vpwDisplayDateFormatter_delegate$lambda$0(this.a);
            }
        });
        this.activationDateFormatter = LazyKt.lazy(new Function0() { // from class: l40.f
            public final Object invoke() {
                return PhotoPassFormatHelper.activationDateFormatter_delegate$lambda$0(this.a);
            }
        });
        this.oneClickPurchaseDateFormatter = LazyKt.lazy(new Function0() { // from class: l40.g
            public final Object invoke() {
                return PhotoPassFormatHelper.oneClickPurchaseDateFormatter_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTimeFormatter activationDateFormatter_delegate$lambda$0(PhotoPassFormatHelper photoPassFormatHelper) {
        return DateTimeFormatter.ofPattern(PhotoPassConstants.ACTIVATE_ENTITLEMENT_DATE_FORMAT, Locale.US).withZone(photoPassFormatHelper.getCustomAppZoneId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final ZoneId customAppZoneId_delegate$lambda$0(PhotoPassFormatHelper photoPassFormatHelper) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[photoPassFormatHelper.config.getParkAffiliation().ordinal()];
        if (i == 1) {
            return ZoneId.of("America/Los_Angeles");
        }
        if (i == 2) {
            return ZoneId.of("America/New_York");
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTimeFormatter displayDateFormatter_delegate$lambda$0(PhotoPassFormatHelper photoPassFormatHelper) {
        return DateTimeFormatter.ofPattern(PhotoPassConstants.DISPLAY_SELECTED_DATE_FORMAT, Locale.US).withZone(photoPassFormatHelper.getCustomAppZoneId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTimeFormatter displayDateTimeFormatter_delegate$lambda$0(PhotoPassFormatHelper photoPassFormatHelper) {
        return DateTimeFormatter.ofPattern(PhotoPassConstants.DISPLAY_SELECTED_DATE_TIME_FORMAT, Locale.US).withZone(photoPassFormatHelper.getCustomAppZoneId());
    }

    private final DateTimeFormatter getActivationDateFormatter() {
        Object value = this.activationDateFormatter.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DateTimeFormatter) value;
    }

    private final ZoneId getCustomAppZoneId() {
        Object value = this.customAppZoneId.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ZoneId) value;
    }

    private final DateTimeFormatter getDisplayDateFormatter() {
        Object value = this.displayDateFormatter.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DateTimeFormatter) value;
    }

    private final DateTimeFormatter getDisplayDateTimeFormatter() {
        Object value = this.displayDateTimeFormatter.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DateTimeFormatter) value;
    }

    private final DateTimeFormatter getInputDateFormatter() {
        Object value = this.inputDateFormatter.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DateTimeFormatter) value;
    }

    private final DateTimeFormatter getOneClickPurchaseDateFormatter() {
        Object value = this.oneClickPurchaseDateFormatter.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DateTimeFormatter) value;
    }

    private final DateTimeFormatter getVpwDisplayDateFormatter() {
        Object value = this.vpwDisplayDateFormatter.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DateTimeFormatter) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTimeFormatter inputDateFormatter_delegate$lambda$0() {
        return DateTimeFormatter.ofPattern(PhotoPassConstants.INPUT_PARSING_DATE_FORMAT, Locale.US).withZone(ZoneOffset.UTC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTimeFormatter oneClickPurchaseDateFormatter_delegate$lambda$0(PhotoPassFormatHelper photoPassFormatHelper) {
        return DateTimeFormatter.ofPattern(PhotoPassConstants.ONE_CLICK_PURCHASE_DATE_FORMAT, Locale.US).withZone(photoPassFormatHelper.getCustomAppZoneId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DateTimeFormatter vpwDisplayDateFormatter_delegate$lambda$0(PhotoPassFormatHelper photoPassFormatHelper) {
        return DateTimeFormatter.ofPattern(PhotoPassConstants.DISPLAY_VIRTUAL_PREVIEW_WALL_DATE_FORMAT, Locale.US).withZone(photoPassFormatHelper.getCustomAppZoneId());
    }

    @NotNull
    public final String applyActivationDateFormat(@NotNull Date displayedDate) {
        Intrinsics.checkNotNullParameter(displayedDate, "displayedDate");
        String str = getActivationDateFormatter().format(displayedDate.toInstant());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String applyDisplayDateFormat(@NotNull Date displayedDate) {
        Intrinsics.checkNotNullParameter(displayedDate, "displayedDate");
        String str = getDisplayDateFormatter().format(displayedDate.toInstant());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String applyDisplayDateTimeFormat(@NotNull Date displayedDate) {
        Intrinsics.checkNotNullParameter(displayedDate, "displayedDate");
        String str = getDisplayDateTimeFormatter().format(displayedDate.toInstant());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final Date applyInputDateFormat(@NotNull String responseDate) {
        Intrinsics.checkNotNullParameter(responseDate, "responseDate");
        if (StringsKt.isBlank(responseDate)) {
            throw new IllegalStateException("The String should not be Empty");
        }
        Date dateFrom = Date.from(LocalDateTime.parse(responseDate, getInputDateFormatter()).atZone((ZoneId) ZoneOffset.UTC).toInstant());
        Intrinsics.checkNotNullExpressionValue(dateFrom, "from(...)");
        return dateFrom;
    }

    @NotNull
    public final String applyOneClickPurchaseDate(@NotNull Date purchaseDate) {
        Intrinsics.checkNotNullParameter(purchaseDate, "purchaseDate");
        String str = getOneClickPurchaseDateFormatter().format(purchaseDate.toInstant());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String applyVPWDisplayDateFormat(@NotNull Date displayedDate) {
        Intrinsics.checkNotNullParameter(displayedDate, "displayedDate");
        String str = getVpwDisplayDateFormatter().format(displayedDate.toInstant());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final Date applyZuluDateFormatFromDisplayString(@NotNull String displayFormat) {
        Intrinsics.checkNotNullParameter(displayFormat, "displayFormat");
        Date dateFrom = Date.from(LocalDate.parse(displayFormat, getDisplayDateFormatter()).atStartOfDay(getCustomAppZoneId()).toInstant());
        Intrinsics.checkNotNullExpressionValue(dateFrom, "from(...)");
        return dateFrom;
    }

    @NotNull
    public final String applyZuluStringFormatFromZuluDate(@NotNull Date zuluDate) {
        Intrinsics.checkNotNullParameter(zuluDate, "zuluDate");
        String str = getInputDateFormatter().format(zuluDate.toInstant());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
