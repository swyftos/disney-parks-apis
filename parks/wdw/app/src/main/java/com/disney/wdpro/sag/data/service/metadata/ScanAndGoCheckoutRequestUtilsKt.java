package com.disney.wdpro.sag.data.service.metadata;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.ScanAndGoCheckoutRequestUtilsKt;
import com.disney.wdpro.sag.data.service.metadata.ext.ProfileServicesExtKt;
import com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManager;
import com.disney.wdpro.sag.data.service.metadata.model.GuestInfo;
import com.disney.wdpro.sag.data.service.metadata.model.GuestMetadata;
import com.disney.wdpro.sag.data.service.metadata.payment.model.FraudDescriptor;
import com.disney.wdpro.sag.data.service.metadata.payment.model.FraudIdentificationInfo;
import com.disney.wdpro.sag.data.service.metadata.payment.model.FraudOrderInfo;
import com.disney.wdpro.sag.data.service.metadata.payment.model.ProductDetailInfo;
import com.disney.wdpro.sag.data.service.metadata.payment.model.ShippingInfo;
import com.disney.wdpro.sag.data.service.metadata.payment.model.StoreInfo;
import com.disney.wdpro.sag.data.service.model.CartItem;
import com.disney.wdpro.secommerce.api.lexvas.SpecialEventsApiClientImpl;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.g0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a-\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001c\u001a\u00020\u001b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&\u001aE\u0010,\u001a\u00020+2\u0006\u0010'\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u00100\u001a1\u00106\u001a\u0002052\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b6\u00107\u001a\u0019\u00108\u001a\u0004\u0018\u00010\u00062\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b8\u00109\u001a\u0017\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010>\"\u0014\u0010@\u001a\u00020?8\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u0010A\"\u0014\u0010B\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010C\"\u0014\u0010D\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bD\u0010C¨\u0006E"}, d2 = {"Lcom/disney/wdpro/sag/data/service/metadata/GuestMetadataWrapper;", "metadataWrapper", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "scanAndGoFeatureToggles", "", "emailVerified", "", "dateLastModified", "Lcom/disney/wdpro/sag/data/service/metadata/model/GuestMetadata;", "buildGuestMetaData", "(Lcom/disney/wdpro/sag/data/service/metadata/GuestMetadataWrapper;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;ZLjava/lang/String;)Lcom/disney/wdpro/sag/data/service/metadata/model/GuestMetadata;", "Lcom/disney/wdpro/service/model/Profile;", "profile", "Lcom/disney/wdpro/sag/data/service/metadata/model/GuestInfo;", "createGuestInfo", "(Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/wdpro/sag/data/service/metadata/model/GuestInfo;", "obtainFirstAvailablePhoneNumberString", "(Lcom/disney/wdpro/service/model/Profile;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/Phone;", "obtainFirstAvailablePhoneNumber", "(Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/wdpro/service/model/Phone;", GuestMetadata.PHONE, "isPhonePresent", "(Lcom/disney/wdpro/service/model/Phone;)Z", "Lcom/disney/wdpro/sag/data/service/metadata/payment/model/FraudDescriptor;", "createFraudDescriptor", "(Lcom/disney/wdpro/sag/data/service/metadata/GuestMetadataWrapper;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;ZLjava/lang/String;)Lcom/disney/wdpro/sag/data/service/metadata/payment/model/FraudDescriptor;", "Lcom/disney/wdpro/sag/data/service/metadata/payment/model/ShippingInfo;", "createShippingInfo", "(Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/wdpro/sag/data/service/metadata/payment/model/ShippingInfo;", "", "Lcom/disney/wdpro/sag/data/service/model/CartItem;", "cartItems", "Lcom/disney/wdpro/sag/data/service/metadata/payment/model/ProductDetailInfo;", "createProductDetailInfoList", "(Ljava/util/List;)Ljava/util/List;", "entry", "createProductDetailInfo", "(Lcom/disney/wdpro/sag/data/service/model/CartItem;)Lcom/disney/wdpro/sag/data/service/metadata/payment/model/ProductDetailInfo;", "orderId", SpecialEventsApiClientImpl.PARAM_STORE_ID, "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/sag/data/service/metadata/payment/model/FraudOrderInfo;", "createFraudOrderInfo", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/commons/x;ZLjava/lang/String;)Lcom/disney/wdpro/sag/data/service/metadata/payment/model/FraudOrderInfo;", "facilityId", "getResortId", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;", "scanAndGoTrustDefenderManager", "Lcom/disney/wdpro/sag/data/service/metadata/payment/model/FraudIdentificationInfo;", "createIdentificationInfo", "(Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;)Lcom/disney/wdpro/sag/data/service/metadata/payment/model/FraudIdentificationInfo;", "createTmxSessionId", "(Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/Facility;", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/sag/data/service/metadata/payment/model/StoreInfo;", "createStoreInfo", "(Lcom/disney/wdpro/facility/model/Facility;)Lcom/disney/wdpro/sag/data/service/metadata/payment/model/StoreInfo;", "", "DEFAULT_QUANTITY", "I", "ORDER_FORMAT_DATE", "Ljava/lang/String;", "ORDER_FORMAT_TIME", "scan-and-go-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoCheckoutRequestUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoCheckoutRequestUtils.kt\ncom/disney/wdpro/sag/data/service/metadata/ScanAndGoCheckoutRequestUtilsKt\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,232:1\n37#2,2:233\n*S KotlinDebug\n*F\n+ 1 ScanAndGoCheckoutRequestUtils.kt\ncom/disney/wdpro/sag/data/service/metadata/ScanAndGoCheckoutRequestUtilsKt\n*L\n194#1:233,2\n*E\n"})
public final class ScanAndGoCheckoutRequestUtilsKt {
    private static final int DEFAULT_QUANTITY = 1;

    @NotNull
    private static final String ORDER_FORMAT_DATE = "yyyy-MM-dd";

    @NotNull
    private static final String ORDER_FORMAT_TIME = "HH:mm:ss";

    @NotNull
    public static final GuestMetadata buildGuestMetaData(@NotNull GuestMetadataWrapper guestMetadataWrapper, @NotNull ScanAndGoFeatureToggles scanAndGoFeatureToggles, boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(guestMetadataWrapper, "metadataWrapper");
        Intrinsics.checkNotNullParameter(scanAndGoFeatureToggles, "scanAndGoFeatureToggles");
        Intrinsics.checkNotNullParameter(str, "dateLastModified");
        return new GuestMetadata(createGuestInfo(guestMetadataWrapper.getProfile()), createFraudDescriptor(guestMetadataWrapper, scanAndGoFeatureToggles, z, str));
    }

    private static final FraudDescriptor createFraudDescriptor(GuestMetadataWrapper guestMetadataWrapper, ScanAndGoFeatureToggles scanAndGoFeatureToggles, boolean z, String str) {
        FraudDescriptor fraudDescriptorBuild = new FraudDescriptor.Builder().setFraudIdentificationInfo(createIdentificationInfo(guestMetadataWrapper.getProfile(), guestMetadataWrapper.getAuthenticationManager(), guestMetadataWrapper.getScanAndGoTrustDefenderManager(), scanAndGoFeatureToggles)).setFraudOrderInfo(createFraudOrderInfo(guestMetadataWrapper.getOrderId(), guestMetadataWrapper.getFacility().getId(), guestMetadataWrapper.getProfile(), guestMetadataWrapper.getTime(), z, str)).setProductDetailInfoList(createProductDetailInfoList(guestMetadataWrapper.getCartItems())).setShippingInfo(createShippingInfo(guestMetadataWrapper.getProfile())).setStoreInfo(createStoreInfo(guestMetadataWrapper.getFacility())).build();
        Intrinsics.checkNotNullExpressionValue(fraudDescriptorBuild, "build(...)");
        return fraudDescriptorBuild;
    }

    private static final FraudOrderInfo createFraudOrderInfo(String str, String str2, Profile profile, x xVar, boolean z, String str3) {
        Pair pair;
        String email;
        TimeZone timeZoneF;
        String displayName;
        TimeZone timeZoneF2;
        SimpleDateFormat simpleDateFormatB;
        SimpleDateFormat simpleDateFormatB2;
        Calendar calendarI;
        String displayName2 = null;
        Date registrationDate = profile != null ? profile.getRegistrationDate() : null;
        if (profile == null || registrationDate == null) {
            pair = new Pair("", "");
        } else {
            SimpleDateFormat simpleDateFormatY = xVar != null ? xVar.y() : null;
            SimpleDateFormat simpleDateFormatZ = xVar != null ? xVar.z() : null;
            pair = new Pair(simpleDateFormatY != null ? simpleDateFormatY.format(registrationDate) : null, simpleDateFormatZ != null ? simpleDateFormatZ.format(registrationDate) : null);
        }
        String str4 = (String) pair.component1();
        String str5 = (String) pair.component2();
        Date time = (xVar == null || (calendarI = xVar.i()) == null) ? null : calendarI.getTime();
        String str6 = (xVar == null || (simpleDateFormatB2 = xVar.b("yyyy-MM-dd")) == null) ? null : simpleDateFormatB2.format(time);
        String str7 = (xVar == null || (simpleDateFormatB = xVar.b(ORDER_FORMAT_TIME)) == null) ? null : simpleDateFormatB.format(time);
        if (xVar != null && (timeZoneF2 = xVar.F()) != null) {
            displayName2 = timeZoneF2.getDisplayName();
        }
        return new FraudOrderInfo(str, getResortId(str2 == null ? "" : str2), (xVar == null || (timeZoneF = xVar.F()) == null || (displayName = timeZoneF.getDisplayName()) == null) ? "" : displayName, str4 == null ? "" : str4, str5 == null ? "" : str5, (profile == null || (email = profile.getEmail()) == null) ? "" : email, str6 == null ? "" : str6, str7 == null ? "" : str7, displayName2 == null ? "" : displayName2, z, str3);
    }

    private static final GuestInfo createGuestInfo(Profile profile) {
        PersonName personName;
        String email;
        if (profile == null || (personName = profile.getName()) == null) {
            personName = new PersonName("", "", "", "", "");
        }
        Object objG = personName.getFirstName().g("");
        Intrinsics.checkNotNullExpressionValue(objG, "or(...)");
        String str = (String) objG;
        String str2 = (String) personName.getMiddleName().g("");
        Object objG2 = personName.getLastName().g("");
        Intrinsics.checkNotNullExpressionValue(objG2, "or(...)");
        String str3 = (String) objG2;
        String strObtainFirstAvailablePhoneNumberString = obtainFirstAvailablePhoneNumberString(profile);
        if (profile == null || (email = profile.getEmail()) == null) {
            email = "";
        }
        return new GuestInfo(str, str2, str3, strObtainFirstAvailablePhoneNumberString, email, ProfileServicesExtKt.toProfileAddress(profile));
    }

    private static final FraudIdentificationInfo createIdentificationInfo(Profile profile, AuthenticationManager authenticationManager, ScanAndGoTrustDefenderManager scanAndGoTrustDefenderManager, ScanAndGoFeatureToggles scanAndGoFeatureToggles) {
        String email;
        FraudIdentificationInfo.Builder builder = new FraudIdentificationInfo.Builder();
        if (profile == null || (email = profile.getEmail()) == null) {
            email = "";
        }
        FraudIdentificationInfo.Builder swid = builder.setEmailAddress(email).setSwid(a.a(authenticationManager));
        if (scanAndGoFeatureToggles.isThreatmetrixEnabled()) {
            swid.setTmxSessionId(createTmxSessionId(scanAndGoTrustDefenderManager));
        }
        FraudIdentificationInfo fraudIdentificationInfoBuild = swid.build();
        Intrinsics.checkNotNullExpressionValue(fraudIdentificationInfoBuild, "build(...)");
        return fraudIdentificationInfoBuild;
    }

    private static final ProductDetailInfo createProductDetailInfo(CartItem cartItem) {
        ProductDetailInfo price = new ProductDetailInfo().setId(cartItem.getId()).setName(cartItem.getName()).setQuantity(1).setPrice(cartItem.getCost());
        Intrinsics.checkNotNullExpressionValue(price, "setPrice(...)");
        return price;
    }

    private static final List<ProductDetailInfo> createProductDetailInfoList(List<CartItem> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<CartItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(createProductDetailInfo(it.next()));
        }
        return arrayList;
    }

    private static final ShippingInfo createShippingInfo(Profile profile) {
        p<String> lastName;
        p<String> middleName;
        p<String> firstName;
        ShippingInfo.Builder builder = new ShippingInfo.Builder();
        PersonName name = profile != null ? profile.getName() : null;
        builder.setFirstName((name == null || (firstName = name.getFirstName()) == null) ? null : (String) firstName.h()).setMiddleName((name == null || (middleName = name.getMiddleName()) == null) ? null : (String) middleName.h()).setLastName((name == null || (lastName = name.getLastName()) == null) ? null : (String) lastName.h()).setDayPhone(obtainFirstAvailablePhoneNumberString(profile));
        Address shippingAddress = profile != null ? profile.getShippingAddress() : null;
        if (shippingAddress != null) {
            builder.setAddressLine1(shippingAddress.getLine1()).setAddressLine2(shippingAddress.getLine2()).setCity(shippingAddress.getCity()).setCountry(shippingAddress.getCountry()).setState(shippingAddress.getStateOrProvince()).setZip(shippingAddress.getPostalCode());
        }
        ShippingInfo shippingInfoBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(shippingInfoBuild, "build(...)");
        return shippingInfoBuild;
    }

    private static final StoreInfo createStoreInfo(Facility facility) {
        StoreInfo storeId = new StoreInfo().setStoreId(FacilityExtensionsKt.getOneSourceId(facility));
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return storeId.setStoreLocation(name);
    }

    private static final String createTmxSessionId(ScanAndGoTrustDefenderManager scanAndGoTrustDefenderManager) {
        return scanAndGoTrustDefenderManager.startProfiling();
    }

    private static final String getResortId(String str) {
        if (y.b(str)) {
            return "";
        }
        String[] strArr = (String[]) StringsKt.split$default(str, new String[]{";"}, false, 0, 6, (Object) null).toArray(new String[0]);
        return !(strArr.length == 0) ? strArr[0] : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isPhonePresent(Phone phone) {
        return (phone == null || y.b(phone.getNumber())) ? false : true;
    }

    private static final Phone obtainFirstAvailablePhoneNumber(Profile profile) {
        if (profile == null) {
            return null;
        }
        Phone homePhone = profile.getHomePhone();
        if (isPhonePresent(homePhone)) {
            return homePhone;
        }
        Phone mobilePhone = profile.getMobilePhone();
        if (isPhonePresent(mobilePhone)) {
            return mobilePhone;
        }
        g0 g0VarQ = g0.q(profile.getPhones());
        final Function1 function1 = new Function1() { // from class: f70.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ScanAndGoCheckoutRequestUtilsKt.isPhonePresent((Phone) obj));
            }
        };
        p pVarP = g0VarQ.p(new t() { // from class: f70.b
            public final boolean apply(Object obj) {
                return ScanAndGoCheckoutRequestUtilsKt.obtainFirstAvailablePhoneNumber$lambda$1(function1, obj);
            }
        });
        if (pVarP.d()) {
            return (Phone) pVarP.c();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean obtainFirstAvailablePhoneNumber$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private static final String obtainFirstAvailablePhoneNumberString(Profile profile) {
        String internationalNumberWithPrefix;
        Phone phoneObtainFirstAvailablePhoneNumber = obtainFirstAvailablePhoneNumber(profile);
        return (phoneObtainFirstAvailablePhoneNumber == null || (internationalNumberWithPrefix = phoneObtainFirstAvailablePhoneNumber.getInternationalNumberWithPrefix()) == null) ? "" : internationalNumberWithPrefix;
    }
}
