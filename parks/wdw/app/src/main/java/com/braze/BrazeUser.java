package com.braze;

import com.braze.BrazeUser;
import com.braze.enums.BrazeDateFormat;
import com.braze.enums.Gender;
import com.braze.enums.Month;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.managers.o;
import com.braze.models.k;
import com.braze.models.outgoing.BrazeLocation;
import com.braze.storage.p1;
import com.braze.storage.u1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import com.braze.support.ValidationUtils;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.r0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001e¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b&\u0010\u0015J\u0017\u0010(\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b(\u0010\u0015J\u0017\u0010*\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b*\u0010\u0015J\u0015\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020+¢\u0006\u0004\b0\u0010.J\u0015\u00102\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0006¢\u0006\u0004\b2\u0010\u0015J\u0015\u00103\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0006¢\u0006\u0004\b3\u0010\u0015J\u0017\u00105\u001a\u00020\u00102\b\u00104\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b5\u0010\u0015J\u0017\u00107\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b7\u0010\u0015J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0010¢\u0006\u0004\b:\u0010;J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u001e¢\u0006\u0004\b:\u0010<J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006¢\u0006\u0004\b:\u0010\u0012J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020=¢\u0006\u0004\b:\u0010>J)\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020?2\b\b\u0002\u0010@\u001a\u00020\u0010H\u0007¢\u0006\u0004\b:\u0010AJ\u001d\u0010B\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006¢\u0006\u0004\bB\u0010\u0012J\u001d\u0010C\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006¢\u0006\u0004\bC\u0010\u0012J%\u0010F\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u000e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060D¢\u0006\u0004\bF\u0010GJ!\u0010I\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\b\b\u0002\u0010H\u001a\u00020\u001eH\u0007¢\u0006\u0004\bI\u0010<JC\u0010P\u001a\u00020O2\u0006\u0010J\u001a\u00020=2\u0006\u0010K\u001a\u00020=2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010=H\u0007¢\u0006\u0004\bP\u0010QJ%\u0010R\u001a\u00020O2\u0006\u00108\u001a\u00020\u00062\u0006\u0010J\u001a\u00020=2\u0006\u0010K\u001a\u00020=¢\u0006\u0004\bR\u0010SJ)\u0010T\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u00012\b\b\u0002\u0010@\u001a\u00020\u0010H\u0007¢\u0006\u0004\bT\u0010UR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010WR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010YR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ZR\u0014\u0010\\\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R$\u0010^\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006c"}, d2 = {"Lcom/braze/BrazeUser;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/braze/storage/u1;", "userCache", "Lcom/braze/managers/h0;", "brazeManager", ResidentOffersDataFactory.EMPTY_STRING, "internalUserId", "Lcom/braze/managers/k0;", "locationManager", "Lcom/braze/storage/p1;", "serverConfigStorageProvider", "<init>", "(Lcom/braze/storage/u1;Lcom/braze/managers/h0;Ljava/lang/String;Lcom/braze/managers/k0;Lcom/braze/storage/p1;)V", "alias", "label", ResidentOffersDataFactory.EMPTY_STRING, "addAlias", "(Ljava/lang/String;Ljava/lang/String;)Z", "firstName", "setFirstName", "(Ljava/lang/String;)Z", "lastName", "setLastName", "email", "setEmail", "Lcom/braze/enums/Gender;", "gender", "setGender", "(Lcom/braze/enums/Gender;)Z", ResidentOffersDataFactory.EMPTY_STRING, "year", "Lcom/braze/enums/Month;", "month", "day", "setDateOfBirth", "(ILcom/braze/enums/Month;I)Z", "country", "setCountry", "homeCity", "setHomeCity", "language", "setLanguage", "Lcom/braze/enums/NotificationSubscriptionType;", "emailNotificationSubscriptionType", "setEmailNotificationSubscriptionType", "(Lcom/braze/enums/NotificationSubscriptionType;)Z", "pushNotificationSubscriptionType", "setPushNotificationSubscriptionType", "subscriptionGroupId", "addToSubscriptionGroup", "removeFromSubscriptionGroup", "phoneNumber", "setPhoneNumber", "lineId", "setLineId", "key", "value", "setCustomUserAttribute", "(Ljava/lang/String;Z)Z", "(Ljava/lang/String;I)Z", ResidentOffersDataFactory.EMPTY_STRING, "(Ljava/lang/String;D)Z", "Lorg/json/JSONObject;", "merge", "(Ljava/lang/String;Lorg/json/JSONObject;Z)Z", "addToCustomAttributeArray", "removeFromCustomAttributeArray", ResidentOffersDataFactory.EMPTY_STRING, "values", "setCustomAttributeArray", "(Ljava/lang/String;[Ljava/lang/String;)Z", "incrementValue", "incrementCustomUserAttribute", f.KEY_LATITUDE, f.KEY_LONGITUDE, "altitude", "accuracy", "verticalAccuracy", ResidentOffersDataFactory.EMPTY_STRING, "setLastKnownLocation", "(DDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "setLocationCustomAttribute", "(Ljava/lang/String;DD)V", "setCustomAttribute", "(Ljava/lang/String;Ljava/lang/Object;Z)Z", "Lcom/braze/storage/u1;", "Lcom/braze/managers/h0;", "Ljava/lang/String;", "Lcom/braze/managers/k0;", "Lcom/braze/storage/p1;", "Ljava/util/concurrent/locks/ReentrantLock;", "userIdLock", "Ljava/util/concurrent/locks/ReentrantLock;", "userId", "getUserId", "()Ljava/lang/String;", "setUserId", "(Ljava/lang/String;)V", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BrazeUser {
    private final com.braze.managers.h0 brazeManager;
    private volatile String internalUserId;
    private final com.braze.managers.k0 locationManager;
    private final p1 serverConfigStorageProvider;
    private final u1 userCache;
    private final ReentrantLock userIdLock;

    public BrazeUser(u1 u1Var, com.braze.managers.h0 h0Var, String str, com.braze.managers.k0 k0Var, p1 p1Var) {
        Intrinsics.checkNotNullParameter(u1Var, "userCache");
        Intrinsics.checkNotNullParameter(h0Var, "brazeManager");
        Intrinsics.checkNotNullParameter(str, "internalUserId");
        Intrinsics.checkNotNullParameter(k0Var, "locationManager");
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        this.userCache = u1Var;
        this.brazeManager = h0Var;
        this.internalUserId = str;
        this.locationManager = k0Var;
        this.serverConfigStorageProvider = p1Var;
        this.userIdLock = new ReentrantLock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addAlias$lambda$4() {
        return "Invalid alias parameter: alias is required to be non-null and non-empty. Not adding alias.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addAlias$lambda$5() {
        return "Invalid label parameter: label is required to be non-null and non-empty. Not adding alias.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addAlias$lambda$7(String str) {
        return "Failed to set alias: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addToCustomAttributeArray$lambda$51() {
        return "Custom attribute key was invalid. Not adding to attribute array.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addToCustomAttributeArray$lambda$52(String str) {
        return "Failed to add custom attribute with key '" + str + "'.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addToSubscriptionGroup$lambda$27() {
        return "Invalid subscription group ID: subscription group ID is required to be non-null and non-empty. Not adding user to subscription group.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String addToSubscriptionGroup$lambda$29(String str) {
        return "Failed to add user to subscription group " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String incrementCustomUserAttribute$lambda$58(String str, int i) {
        return "Failed to increment custom attribute " + str + " by " + i + ".";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeFromCustomAttributeArray$lambda$53() {
        return "Custom attribute key was invalid. Not removing from attribute array.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeFromCustomAttributeArray$lambda$54(String str) {
        return "Failed to remove custom attribute with key '" + str + "'.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeFromSubscriptionGroup$lambda$30() {
        return "Invalid subscription group ID: subscription group ID is required to be non-null and non-empty. Not removing user from subscription group.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String removeFromSubscriptionGroup$lambda$32(String str) {
        return "Failed to remove user from subscription group " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCountry$lambda$19() {
        return "Invalid country parameter: country is required to be non-blank. Not setting country.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCountry$lambda$20(String str) {
        return "Failed to set country to: " + str;
    }

    public static /* synthetic */ boolean setCustomAttribute$default(BrazeUser brazeUser, String str, Object obj, boolean z, int i, Object obj2) {
        if ((i & 4) != 0) {
            z = false;
        }
        return brazeUser.setCustomAttribute(str, obj, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttribute$lambda$70() {
        return "Custom attribute key cannot be null.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttribute$lambda$73$lambda$71(String str, Object obj) {
        return "Could not add unsupported custom attribute value with key: " + str + " and value: " + obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttribute$lambda$73$lambda$72(String str, Object obj) {
        return "Could not build NestedCustomAttributeEvent for key " + str + " and " + obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomAttributeArray$lambda$55(String str) {
        return "Failed to set custom attribute array with key: '" + str + "'.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttribute$lambda$43(String str) {
        return "Failed to set custom boolean attribute " + str + ".";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttribute$lambda$44(String str) {
        return "Failed to set custom integer attribute " + str + ".";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttribute$lambda$47(String str) {
        return "Failed to set custom string attribute " + str + ".";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttribute$lambda$48(String str) {
        return "Failed to set custom double attribute " + str + ".";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setCustomUserAttribute$lambda$49(String str, JSONObject jSONObject) {
        return "Failed to set custom json attribute " + str + " with value \n" + JsonUtils.getPrettyPrintedString(jSONObject) + ".";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setDateOfBirth$lambda$18(int i, Month month, int i2) {
        return "Failed to set date of birth to: " + i + "-" + month.getValue() + "-" + i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmail$lambda$12() {
        return "Invalid email parameter: email is required to be non-empty. Not setting email.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmail$lambda$15$lambda$14(String str) {
        return "Email address is not valid: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmail$lambda$16(String str) {
        return "Failed to set email to: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setEmailNotificationSubscriptionType$lambda$25(NotificationSubscriptionType notificationSubscriptionType) {
        return "Failed to set email notification subscription to: " + notificationSubscriptionType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setFirstName$lambda$8() {
        return "Invalid first name parameter: first name is required to be non-empty. Not setting first name.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setFirstName$lambda$9(String str) {
        return "Failed to set first name to: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setGender$lambda$17(Gender gender) {
        return "Failed to set gender to: " + gender;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setHomeCity$lambda$21() {
        return "Invalid home city parameter: home city is required to be non-blank. Not setting home city.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setHomeCity$lambda$22(String str) {
        return "Failed to set home city to: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLanguage$lambda$23() {
        return "Invalid language parameter: language is required to be non-empty. Not setting language.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLanguage$lambda$24(String str) {
        return "Failed to set language to: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void setLastKnownLocation$default(BrazeUser brazeUser, double d, double d2, Double d3, Double d4, Double d5, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 4) != 0) {
            d3 = null;
        }
        if ((i & 8) != 0) {
            d4 = null;
        }
        if ((i & 16) != 0) {
            d5 = null;
        }
        brazeUser.setLastKnownLocation(d, d2, d3, d4, d5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLastKnownLocation$lambda$62() {
        return "Failed to manually set location.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLastName$lambda$10() {
        return "Invalid last name parameter: last name is required to be non-empty. Not setting last name.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLastName$lambda$11(String str) {
        return "Failed to set last name to: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLineId$lambda$38() {
        return "Invalid LINE ID parameter: LINE ID is required to be non-empty or null. Not setting LINE ID.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLineId$lambda$41$lambda$40(String str) {
        return "LINE ID is longer than 33 characters: Failed to set LINE ID: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLineId$lambda$42(String str) {
        return "Failed to set LINE ID to: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLocationCustomAttribute$lambda$63() {
        return "Custom location attribute key was invalid. Not setting attribute.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLocationCustomAttribute$lambda$64(double d, double d2) {
        return "Cannot set custom location attribute due with invalid latitude '" + d + " and longitude '" + d2 + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLocationCustomAttribute$lambda$66(String str, double d, double d2) {
        return "Failed to set custom location attribute with key '" + str + "' and latitude '" + d + "' and longitude '" + d2 + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPhoneNumber$lambda$33() {
        return "Invalid phone number parameter: phone number is required to be non-empty. Not setting phone number.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPhoneNumber$lambda$36$lambda$35(String str) {
        return "Phone number contains invalid characters (allowed are digits, spaces, or any of the following +.-()): " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPhoneNumber$lambda$37(String str) {
        return "Failed to set phone number to: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setPushNotificationSubscriptionType$lambda$26(NotificationSubscriptionType notificationSubscriptionType) {
        return "Failed to set push notification subscription to: " + notificationSubscriptionType;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean addAlias(final String alias, String label) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(label, "label");
        if (StringsKt.isBlank(alias)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.l7
                public final Object invoke() {
                    return BrazeUser.addAlias$lambda$4();
                }
            }, 6, (Object) null);
            return false;
        }
        if (StringsKt.isBlank(label)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.m7
                public final Object invoke() {
                    return BrazeUser.addAlias$lambda$5();
                }
            }, 6, (Object) null);
            return false;
        }
        try {
            k kVarS = com.braze.models.outgoing.event.b.g.s(alias, label);
            if (kVarS == null) {
                return false;
            }
            brazeUser = this;
            try {
                return ((com.braze.managers.q) brazeUser.brazeManager).a(kVarS);
            } catch (Exception e) {
                e = e;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: bf.n7
                    public final Object invoke() {
                        return BrazeUser.addAlias$lambda$7(alias);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            brazeUser = this;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean addToCustomAttributeArray(final String key, String value) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            if (!com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.z6
                    public final Object invoke() {
                        return BrazeUser.addToCustomAttributeArray$lambda$51();
                    }
                }, 6, (Object) null);
                return false;
            }
            if (!com.braze.support.d.c(value)) {
                return false;
            }
            k kVarA = com.braze.models.outgoing.event.b.g.a(ValidationUtils.ensureBrazeFieldLength(key), ValidationUtils.ensureBrazeFieldLength(value));
            if (kVarA == null) {
                return false;
            }
            return ((com.braze.managers.q) this.brazeManager).a(kVarA);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.a7
                public final Object invoke() {
                    return BrazeUser.addToCustomAttributeArray$lambda$52(key);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean addToSubscriptionGroup(final String subscriptionGroupId) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        Intrinsics.checkNotNullParameter(subscriptionGroupId, "subscriptionGroupId");
        try {
            if (StringsKt.isBlank(subscriptionGroupId)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.k6
                    public final Object invoke() {
                        return BrazeUser.addToSubscriptionGroup$lambda$27();
                    }
                }, 6, (Object) null);
                return false;
            }
            k kVarA = com.braze.models.outgoing.event.b.g.a(subscriptionGroupId, com.braze.enums.f.SUBSCRIBED);
            if (kVarA == null) {
                return true;
            }
            brazeUser = this;
            try {
                ((com.braze.managers.q) brazeUser.brazeManager).a(kVarA);
                return true;
            } catch (Exception e) {
                e = e;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.l6
                    public final Object invoke() {
                        return BrazeUser.addToSubscriptionGroup$lambda$29(subscriptionGroupId);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            brazeUser = this;
        }
    }

    public final String getUserId() {
        ReentrantLock reentrantLock = this.userIdLock;
        reentrantLock.lock();
        try {
            return this.internalUserId;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean incrementCustomUserAttribute(final String key, final int incrementValue) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (!com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                return false;
            }
            k kVarA = com.braze.models.outgoing.event.b.g.a(ValidationUtils.ensureBrazeFieldLength(key), incrementValue);
            if (kVarA == null) {
                return false;
            }
            return ((com.braze.managers.q) this.brazeManager).a(kVarA);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.j6
                public final Object invoke() {
                    return BrazeUser.incrementCustomUserAttribute$lambda$58(key, incrementValue);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean removeFromCustomAttributeArray(final String key, String value) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            if (!com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.h6
                    public final Object invoke() {
                        return BrazeUser.removeFromCustomAttributeArray$lambda$53();
                    }
                }, 6, (Object) null);
                return false;
            }
            if (!com.braze.support.d.c(value)) {
                return false;
            }
            k kVarQ = com.braze.models.outgoing.event.b.g.q(ValidationUtils.ensureBrazeFieldLength(key), ValidationUtils.ensureBrazeFieldLength(value));
            if (kVarQ == null) {
                return false;
            }
            return ((com.braze.managers.q) this.brazeManager).a(kVarQ);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.i6
                public final Object invoke() {
                    return BrazeUser.removeFromCustomAttributeArray$lambda$54(key);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean removeFromSubscriptionGroup(final String subscriptionGroupId) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        Intrinsics.checkNotNullParameter(subscriptionGroupId, "subscriptionGroupId");
        try {
            if (StringsKt.isBlank(subscriptionGroupId)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.w7
                    public final Object invoke() {
                        return BrazeUser.removeFromSubscriptionGroup$lambda$30();
                    }
                }, 6, (Object) null);
                return false;
            }
            k kVarA = com.braze.models.outgoing.event.b.g.a(subscriptionGroupId, com.braze.enums.f.UNSUBSCRIBED);
            if (kVarA == null) {
                return true;
            }
            brazeUser = this;
            try {
                ((com.braze.managers.q) brazeUser.brazeManager).a(kVarA);
                return true;
            } catch (Exception e) {
                e = e;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.c6
                    public final Object invoke() {
                        return BrazeUser.removeFromSubscriptionGroup$lambda$32(subscriptionGroupId);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            brazeUser = this;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCountry(final String country) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        if (country != null) {
            try {
                if (StringsKt.isBlank(country)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.n6
                        public final Object invoke() {
                            return BrazeUser.setCountry$lambda$19();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e) {
                e = e;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.o6
                    public final Object invoke() {
                        return BrazeUser.setCountry$lambda$20(country);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new a0(brazeUser, country, null), 3, (Object) null);
            return true;
        } catch (Exception e2) {
            e = e2;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.o6
                public final Object invoke() {
                    return BrazeUser.setCountry$lambda$20(country);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomAttribute(final String key, final Object value, boolean merge) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.i7
                public final Object invoke() {
                    return BrazeUser.setCustomAttribute$lambda$70();
                }
            }, 6, (Object) null);
            return false;
        }
        final String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(key);
        final Object objA = com.braze.support.d.a.a(value, 0);
        if (objA == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.r7
                public final Object invoke() {
                    return BrazeUser.setCustomAttribute$lambda$73$lambda$71(key, value);
                }
            }, 6, (Object) null);
            return false;
        }
        if (!(objA instanceof JSONObject) || !merge) {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new b0(this, strEnsureBrazeFieldLength, objA, null), 3, (Object) null);
            return true;
        }
        k kVarA = com.braze.models.outgoing.event.b.g.a(strEnsureBrazeFieldLength, (JSONObject) objA);
        if (kVarA != null) {
            return ((com.braze.managers.q) this.brazeManager).a(kVarA);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.s7
            public final Object invoke() {
                return BrazeUser.setCustomAttribute$lambda$73$lambda$72(strEnsureBrazeFieldLength, objA);
            }
        }, 6, (Object) null);
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomAttributeArray(final String key, String[] values) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        try {
            if (!com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                return false;
            }
            String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(key);
            Intrinsics.checkNotNullParameter(values, "values");
            ArrayList arrayList = new ArrayList(values.length);
            for (String str : values) {
                arrayList.add(ValidationUtils.ensureBrazeFieldLength(str));
            }
            k kVarA = com.braze.models.outgoing.event.b.g.a(strEnsureBrazeFieldLength, (String[]) arrayList.toArray(new String[0]));
            if (kVarA == null) {
                return false;
            }
            return ((com.braze.managers.q) this.brazeManager).a(kVarA);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.d6
                public final Object invoke() {
                    return BrazeUser.setCustomAttributeArray$lambda$55(key);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomUserAttribute(String key, boolean value) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            brazeUser = this;
            str = key;
            try {
                return setCustomAttribute$default(brazeUser, str, Boolean.valueOf(value), false, 4, null);
            } catch (Exception e) {
                e = e;
                final String str2 = str;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.m6
                    public final Object invoke() {
                        return BrazeUser.setCustomUserAttribute$lambda$43(str2);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            brazeUser = this;
            str = key;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setDateOfBirth(int year, final Month month, int day) throws NoWhenBranchMatchedException {
        final int i;
        final int i2;
        Intrinsics.checkNotNullParameter(month, "month");
        try {
            i = year;
            i2 = day;
            try {
                kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new c0(this, DateTimeUtils.formatDate$default(DateTimeUtils.createDate$default(i, month.getValue(), i2, 0, 0, 0, 56, null), BrazeDateFormat.SHORT, null, 2, null), null), 3, (Object) null);
                return true;
            } catch (Exception e) {
                e = e;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.f7
                    public final Object invoke() {
                        return BrazeUser.setDateOfBirth$lambda$18(i, month, i2);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            i = year;
            i2 = day;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setEmail(final String email) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        String string;
        if (email != null) {
            try {
                if (StringsKt.isBlank(email)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.e6
                        public final Object invoke() {
                            return BrazeUser.setEmail$lambda$12();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e) {
                e = e;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.g6
                    public final Object invoke() {
                        return BrazeUser.setEmail$lambda$16(email);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        if (email != null) {
            int length = email.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare(email.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            string = email.subSequence(i, length + 1).toString();
        } else {
            string = null;
        }
        if (string != null && !ValidationUtils.isValidEmailAddress(string)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: bf.f6
                public final Object invoke() {
                    return BrazeUser.setEmail$lambda$15$lambda$14(email);
                }
            }, 7, (Object) null);
            return false;
        }
        brazeUser = this;
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new d0(brazeUser, string, null), 3, (Object) null);
            return true;
        } catch (Exception e2) {
            e = e2;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.g6
                public final Object invoke() {
                    return BrazeUser.setEmail$lambda$16(email);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setEmailNotificationSubscriptionType(final NotificationSubscriptionType emailNotificationSubscriptionType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(emailNotificationSubscriptionType, "emailNotificationSubscriptionType");
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new e0(this, emailNotificationSubscriptionType, null), 3, (Object) null);
            return true;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.s6
                public final Object invoke() {
                    return BrazeUser.setEmailNotificationSubscriptionType$lambda$25(emailNotificationSubscriptionType);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setFirstName(final String firstName) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        if (firstName != null) {
            try {
                if (StringsKt.isBlank(firstName)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.w6
                        public final Object invoke() {
                            return BrazeUser.setFirstName$lambda$8();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e) {
                e = e;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.y6
                    public final Object invoke() {
                        return BrazeUser.setFirstName$lambda$9(firstName);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new f0(brazeUser, firstName, null), 3, (Object) null);
            return true;
        } catch (Exception e2) {
            e = e2;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.y6
                public final Object invoke() {
                    return BrazeUser.setFirstName$lambda$9(firstName);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setGender(final Gender gender) throws NoWhenBranchMatchedException {
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new g0(this, gender, null), 3, (Object) null);
            return true;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.t6
                public final Object invoke() {
                    return BrazeUser.setGender$lambda$17(gender);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setHomeCity(final String homeCity) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        if (homeCity != null) {
            try {
                if (StringsKt.isBlank(homeCity)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.d7
                        public final Object invoke() {
                            return BrazeUser.setHomeCity$lambda$21();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e) {
                e = e;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.e7
                    public final Object invoke() {
                        return BrazeUser.setHomeCity$lambda$22(homeCity);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new h0(brazeUser, homeCity, null), 3, (Object) null);
            return true;
        } catch (Exception e2) {
            e = e2;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.e7
                public final Object invoke() {
                    return BrazeUser.setHomeCity$lambda$22(homeCity);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setLanguage(final String language) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        if (language != null) {
            try {
                if (StringsKt.isBlank(language)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.u6
                        public final Object invoke() {
                            return BrazeUser.setLanguage$lambda$23();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e) {
                e = e;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.v6
                    public final Object invoke() {
                        return BrazeUser.setLanguage$lambda$24(language);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new i0(brazeUser, language, null), 3, (Object) null);
            return true;
        } catch (Exception e2) {
            e = e2;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.v6
                public final Object invoke() {
                    return BrazeUser.setLanguage$lambda$24(language);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setLastKnownLocation(double latitude, double longitude, Double altitude, Double accuracy, Double verticalAccuracy) throws NoWhenBranchMatchedException {
        try {
            ((o) this.locationManager).a(new BrazeLocation(latitude, longitude, altitude, accuracy, verticalAccuracy));
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.x6
                public final Object invoke() {
                    return BrazeUser.setLastKnownLocation$lambda$62();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setLastName(final String lastName) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        if (lastName != null) {
            try {
                if (StringsKt.isBlank(lastName)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.b7
                        public final Object invoke() {
                            return BrazeUser.setLastName$lambda$10();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e) {
                e = e;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.c7
                    public final Object invoke() {
                        return BrazeUser.setLastName$lambda$11(lastName);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new j0(brazeUser, lastName, null), 3, (Object) null);
            return true;
        } catch (Exception e2) {
            e = e2;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.c7
                public final Object invoke() {
                    return BrazeUser.setLastName$lambda$11(lastName);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setLineId(final String lineId) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        final String string;
        if (lineId != null) {
            try {
                if (StringsKt.isBlank(lineId)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.g7
                        public final Object invoke() {
                            return BrazeUser.setLineId$lambda$38();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e) {
                e = e;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.j7
                    public final Object invoke() {
                        return BrazeUser.setLineId$lambda$42(lineId);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        if (lineId != null) {
            int length = lineId.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare(lineId.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            string = lineId.subSequence(i, length + 1).toString();
        } else {
            string = null;
        }
        if (string != null && !ValidationUtils.isValidLineId(string)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.h7
                public final Object invoke() {
                    return BrazeUser.setLineId$lambda$41$lambda$40(string);
                }
            }, 6, (Object) null);
            return false;
        }
        brazeUser = this;
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new k0(brazeUser, string, null), 3, (Object) null);
            return true;
        } catch (Exception e2) {
            e = e2;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.j7
                public final Object invoke() {
                    return BrazeUser.setLineId$lambda$42(lineId);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setLocationCustomAttribute(final String key, final double latitude, final double longitude) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (!com.braze.support.d.a(key, this.serverConfigStorageProvider.e())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.p6
                    public final Object invoke() {
                        return BrazeUser.setLocationCustomAttribute$lambda$63();
                    }
                }, 6, (Object) null);
                return;
            }
            if (ValidationUtils.isValidLocation(latitude, longitude)) {
                k kVarA = com.braze.models.outgoing.event.b.g.a(ValidationUtils.ensureBrazeFieldLength(key), latitude, longitude);
                if (kVarA != null) {
                    ((com.braze.managers.q) this.brazeManager).a(kVarA);
                    return;
                }
                return;
            }
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.q6
                    public final Object invoke() {
                        return BrazeUser.setLocationCustomAttribute$lambda$64(latitude, longitude);
                    }
                }, 6, (Object) null);
            } catch (Exception e) {
                e = e;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.r6
                    public final Object invoke() {
                        return BrazeUser.setLocationCustomAttribute$lambda$66(key, latitude, longitude);
                    }
                }, 4, (Object) null);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setPhoneNumber(final String phoneNumber) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        final String string;
        if (phoneNumber != null) {
            try {
                if (StringsKt.isBlank(phoneNumber)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.t7
                        public final Object invoke() {
                            return BrazeUser.setPhoneNumber$lambda$33();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e) {
                e = e;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.v7
                    public final Object invoke() {
                        return BrazeUser.setPhoneNumber$lambda$37(phoneNumber);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        if (phoneNumber != null) {
            int length = phoneNumber.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare(phoneNumber.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            string = phoneNumber.subSequence(i, length + 1).toString();
        } else {
            string = null;
        }
        if (string != null && !ValidationUtils.isValidPhoneNumber(string)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bf.u7
                public final Object invoke() {
                    return BrazeUser.setPhoneNumber$lambda$36$lambda$35(string);
                }
            }, 6, (Object) null);
            return false;
        }
        brazeUser = this;
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new l0(brazeUser, string, null), 3, (Object) null);
            return true;
        } catch (Exception e2) {
            e = e2;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.v7
                public final Object invoke() {
                    return BrazeUser.setPhoneNumber$lambda$37(phoneNumber);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setPushNotificationSubscriptionType(final NotificationSubscriptionType pushNotificationSubscriptionType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(pushNotificationSubscriptionType, "pushNotificationSubscriptionType");
        try {
            kotlinx.coroutines.i.d(com.braze.coroutine.f.a, (CoroutineContext) null, (r0) null, new m0(this, pushNotificationSubscriptionType, null), 3, (Object) null);
            return true;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.k7
                public final Object invoke() {
                    return BrazeUser.setPushNotificationSubscriptionType$lambda$26(pushNotificationSubscriptionType);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomUserAttribute(String key, int value) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            brazeUser = this;
            str = key;
            try {
                return setCustomAttribute$default(brazeUser, str, Integer.valueOf(value), false, 4, null);
            } catch (Exception e) {
                e = e;
                final String str2 = str;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.q7
                    public final Object invoke() {
                        return BrazeUser.setCustomUserAttribute$lambda$44(str2);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            brazeUser = this;
            str = key;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomUserAttribute(final String key, String value) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return setCustomAttribute$default(this, key, value, false, 4, null);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.b6
                public final Object invoke() {
                    return BrazeUser.setCustomUserAttribute$lambda$47(key);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomUserAttribute(String key, double value) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            brazeUser = this;
            str = key;
            try {
                return setCustomAttribute$default(brazeUser, str, Double.valueOf(value), false, 4, null);
            } catch (Exception e) {
                e = e;
                final String str2 = str;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.p7
                    public final Object invoke() {
                        return BrazeUser.setCustomUserAttribute$lambda$48(str2);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
            brazeUser = this;
            str = key;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomUserAttribute(final String key, final JSONObject value, boolean merge) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return setCustomAttribute(key, value, merge);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bf.o7
                public final Object invoke() {
                    return BrazeUser.setCustomUserAttribute$lambda$49(key, value);
                }
            }, 4, (Object) null);
            return false;
        }
    }
}
