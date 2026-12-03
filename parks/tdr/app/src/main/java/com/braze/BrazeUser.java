package com.braze;

import Xa.L;
import com.braze.BrazeUser;
import com.braze.coroutine.f;
import com.braze.enums.BrazeDateFormat;
import com.braze.enums.Gender;
import com.braze.enums.Month;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.enums.g;
import com.braze.managers.m0;
import com.braze.managers.p0;
import com.braze.managers.r;
import com.braze.models.k;
import com.braze.storage.b3;
import com.braze.storage.n3;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import com.braze.support.ValidationUtils;
import com.braze.support.d;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001e¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b&\u0010\u0015J\u0017\u0010(\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b(\u0010\u0015J\u0017\u0010*\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b*\u0010\u0015J\u0015\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020+¢\u0006\u0004\b0\u0010.J\u0015\u00102\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0006¢\u0006\u0004\b2\u0010\u0015J\u0015\u00103\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0006¢\u0006\u0004\b3\u0010\u0015J\u0017\u00105\u001a\u00020\u00102\b\u00104\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b5\u0010\u0015J\u0017\u00107\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b7\u0010\u0015J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0010¢\u0006\u0004\b:\u0010;J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u001e¢\u0006\u0004\b:\u0010<J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006¢\u0006\u0004\b:\u0010\u0012J\u001d\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020=¢\u0006\u0004\b:\u0010>J)\u0010:\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020?2\b\b\u0002\u0010@\u001a\u00020\u0010H\u0007¢\u0006\u0004\b:\u0010AJ\u001d\u0010B\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006¢\u0006\u0004\bB\u0010\u0012J\u001d\u0010C\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u0006¢\u0006\u0004\bC\u0010\u0012J%\u0010F\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u000e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060D¢\u0006\u0004\bF\u0010GJ!\u0010I\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\b\b\u0002\u0010H\u001a\u00020\u001eH\u0007¢\u0006\u0004\bI\u0010<J%\u0010M\u001a\u00020L2\u0006\u00108\u001a\u00020\u00062\u0006\u0010J\u001a\u00020=2\u0006\u0010K\u001a\u00020=¢\u0006\u0004\bM\u0010NJ)\u0010O\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u00012\b\b\u0002\u0010@\u001a\u00020\u0010H\u0007¢\u0006\u0004\bO\u0010PR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010QR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010RR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010SR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010UR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR$\u0010Y\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Lcom/braze/BrazeUser;", "", "Lcom/braze/storage/n3;", "userCache", "Lcom/braze/managers/m0;", "brazeManager", "", "internalUserId", "Lcom/braze/managers/p0;", "locationManager", "Lcom/braze/storage/b3;", "serverConfigStorageProvider", "<init>", "(Lcom/braze/storage/n3;Lcom/braze/managers/m0;Ljava/lang/String;Lcom/braze/managers/p0;Lcom/braze/storage/b3;)V", "alias", "label", "", "addAlias", "(Ljava/lang/String;Ljava/lang/String;)Z", "firstName", "setFirstName", "(Ljava/lang/String;)Z", "lastName", "setLastName", "email", "setEmail", "Lcom/braze/enums/Gender;", "gender", "setGender", "(Lcom/braze/enums/Gender;)Z", "", "year", "Lcom/braze/enums/Month;", "month", "day", "setDateOfBirth", "(ILcom/braze/enums/Month;I)Z", "country", "setCountry", "homeCity", "setHomeCity", "language", "setLanguage", "Lcom/braze/enums/NotificationSubscriptionType;", "emailNotificationSubscriptionType", "setEmailNotificationSubscriptionType", "(Lcom/braze/enums/NotificationSubscriptionType;)Z", "pushNotificationSubscriptionType", "setPushNotificationSubscriptionType", "subscriptionGroupId", "addToSubscriptionGroup", "removeFromSubscriptionGroup", "phoneNumber", "setPhoneNumber", "lineId", "setLineId", "key", "value", "setCustomUserAttribute", "(Ljava/lang/String;Z)Z", "(Ljava/lang/String;I)Z", "", "(Ljava/lang/String;D)Z", "Lorg/json/JSONObject;", "merge", "(Ljava/lang/String;Lorg/json/JSONObject;Z)Z", "addToCustomAttributeArray", "removeFromCustomAttributeArray", "", "values", "setCustomAttributeArray", "(Ljava/lang/String;[Ljava/lang/String;)Z", "incrementValue", "incrementCustomUserAttribute", "latitude", "longitude", "Lza/G;", "setLocationCustomAttribute", "(Ljava/lang/String;DD)V", "setCustomAttribute", "(Ljava/lang/String;Ljava/lang/Object;Z)Z", "Lcom/braze/storage/n3;", "Lcom/braze/managers/m0;", "Ljava/lang/String;", "Lcom/braze/managers/p0;", "Lcom/braze/storage/b3;", "Ljava/util/concurrent/locks/ReentrantLock;", "userIdLock", "Ljava/util/concurrent/locks/ReentrantLock;", "userId", "getUserId", "()Ljava/lang/String;", "setUserId", "(Ljava/lang/String;)V", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BrazeUser {
    private final m0 brazeManager;
    private volatile String internalUserId;
    private final p0 locationManager;
    private final b3 serverConfigStorageProvider;
    private final n3 userCache;
    private final ReentrantLock userIdLock;

    public BrazeUser(n3 n3Var, m0 m0Var, String str, p0 p0Var, b3 b3Var) {
        kotlin.jvm.internal.t.f(n3Var, "userCache");
        kotlin.jvm.internal.t.f(m0Var, "brazeManager");
        kotlin.jvm.internal.t.f(str, "internalUserId");
        kotlin.jvm.internal.t.f(p0Var, "locationManager");
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        this.userCache = n3Var;
        this.brazeManager = m0Var;
        this.internalUserId = str;
        this.locationManager = p0Var;
        this.serverConfigStorageProvider = b3Var;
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
    public static final String incrementCustomUserAttribute$lambda$58(String str, int i5) {
        return "Failed to increment custom attribute " + str + " by " + i5 + ".";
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

    public static /* synthetic */ boolean setCustomAttribute$default(BrazeUser brazeUser, String str, Object obj, boolean z4, int i5, Object obj2) {
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        return brazeUser.setCustomAttribute(str, obj, z4);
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
    public static final String setDateOfBirth$lambda$18(int i5, Month month, int i6) {
        return "Failed to set date of birth to: " + i5 + "-" + month.getValue() + "-" + i6;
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
    public static final String setLocationCustomAttribute$lambda$64(double d5, double d6) {
        return "Cannot set custom location attribute due with invalid latitude '" + d5 + " and longitude '" + d6 + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setLocationCustomAttribute$lambda$66(String str, double d5, double d6) {
        return "Failed to set custom location attribute with key '" + str + "' and latitude '" + d5 + "' and longitude '" + d6 + "'";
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
        kotlin.jvm.internal.t.f(alias, "alias");
        kotlin.jvm.internal.t.f(label, "label");
        if (Ua.s.i0(alias)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.g3
                public final Object invoke() {
                    return BrazeUser.addAlias$lambda$4();
                }
            }, 6, (Object) null);
            return false;
        }
        if (Ua.s.i0(label)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.h3
                public final Object invoke() {
                    return BrazeUser.addAlias$lambda$5();
                }
            }, 6, (Object) null);
            return false;
        }
        try {
            k kVarS = com.braze.models.outgoing.event.b.f14798g.s(alias, label);
            if (kVarS == null) {
                return false;
            }
            brazeUser = this;
            try {
                return ((r) brazeUser.brazeManager).a(kVarS);
            } catch (Exception e5) {
                e = e5;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.E, (Throwable) e, false, new Ka.a() { // from class: C2.i3
                    public final Object invoke() {
                        return BrazeUser.addAlias$lambda$7(alias);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e6) {
            e = e6;
            brazeUser = this;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean addToCustomAttributeArray(final String key, String value) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(key, "key");
        kotlin.jvm.internal.t.f(value, "value");
        try {
            if (!d.a(key, this.serverConfigStorageProvider.e())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.T2
                    public final Object invoke() {
                        return BrazeUser.addToCustomAttributeArray$lambda$51();
                    }
                }, 6, (Object) null);
                return false;
            }
            if (!d.c(value)) {
                return false;
            }
            k kVarA = com.braze.models.outgoing.event.b.f14798g.a(ValidationUtils.ensureBrazeFieldLength(key), ValidationUtils.ensureBrazeFieldLength(value));
            if (kVarA == null) {
                return false;
            }
            return ((r) this.brazeManager).a(kVarA);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.V2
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
        kotlin.jvm.internal.t.f(subscriptionGroupId, "subscriptionGroupId");
        try {
            if (Ua.s.i0(subscriptionGroupId)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.F2
                    public final Object invoke() {
                        return BrazeUser.addToSubscriptionGroup$lambda$27();
                    }
                }, 6, (Object) null);
                return false;
            }
            k kVarA = com.braze.models.outgoing.event.b.f14798g.a(subscriptionGroupId, g.SUBSCRIBED);
            if (kVarA == null) {
                return true;
            }
            brazeUser = this;
            try {
                ((r) brazeUser.brazeManager).a(kVarA);
                return true;
            } catch (Exception e5) {
                e = e5;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.G2
                    public final Object invoke() {
                        return BrazeUser.addToSubscriptionGroup$lambda$29(subscriptionGroupId);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e6) {
            e = e6;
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
        kotlin.jvm.internal.t.f(key, "key");
        try {
            if (!d.a(key, this.serverConfigStorageProvider.e())) {
                return false;
            }
            k kVarA = com.braze.models.outgoing.event.b.f14798g.a(ValidationUtils.ensureBrazeFieldLength(key), incrementValue);
            if (kVarA == null) {
                return false;
            }
            return ((r) this.brazeManager).a(kVarA);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.E2
                public final Object invoke() {
                    return BrazeUser.incrementCustomUserAttribute$lambda$58(key, incrementValue);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean removeFromCustomAttributeArray(final String key, String value) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(key, "key");
        kotlin.jvm.internal.t.f(value, "value");
        try {
            if (!d.a(key, this.serverConfigStorageProvider.e())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.C2
                    public final Object invoke() {
                        return BrazeUser.removeFromCustomAttributeArray$lambda$53();
                    }
                }, 6, (Object) null);
                return false;
            }
            if (!d.c(value)) {
                return false;
            }
            k kVarQ = com.braze.models.outgoing.event.b.f14798g.q(ValidationUtils.ensureBrazeFieldLength(key), ValidationUtils.ensureBrazeFieldLength(value));
            if (kVarQ == null) {
                return false;
            }
            return ((r) this.brazeManager).a(kVarQ);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.D2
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
        kotlin.jvm.internal.t.f(subscriptionGroupId, "subscriptionGroupId");
        try {
            if (Ua.s.i0(subscriptionGroupId)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.q3
                    public final Object invoke() {
                        return BrazeUser.removeFromSubscriptionGroup$lambda$30();
                    }
                }, 6, (Object) null);
                return false;
            }
            k kVarA = com.braze.models.outgoing.event.b.f14798g.a(subscriptionGroupId, g.UNSUBSCRIBED);
            if (kVarA == null) {
                return true;
            }
            brazeUser = this;
            try {
                ((r) brazeUser.brazeManager).a(kVarA);
                return true;
            } catch (Exception e5) {
                e = e5;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.r3
                    public final Object invoke() {
                        return BrazeUser.removeFromSubscriptionGroup$lambda$32(subscriptionGroupId);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e6) {
            e = e6;
            brazeUser = this;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCountry(final String country) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        if (country != null) {
            try {
                if (Ua.s.i0(country)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.H2
                        public final Object invoke() {
                            return BrazeUser.setCountry$lambda$19();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e5) {
                e = e5;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.I2
                    public final Object invoke() {
                        return BrazeUser.setCountry$lambda$20(country);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new z(brazeUser, country, null), 3, (Object) null);
            return true;
        } catch (Exception e6) {
            e = e6;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.I2
                public final Object invoke() {
                    return BrazeUser.setCountry$lambda$20(country);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomAttribute(final String key, final Object value, boolean merge) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(key, "key");
        kotlin.jvm.internal.t.f(value, "value");
        if (!d.a(key, this.serverConfigStorageProvider.e())) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.y2
                public final Object invoke() {
                    return BrazeUser.setCustomAttribute$lambda$70();
                }
            }, 6, (Object) null);
            return false;
        }
        final String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(key);
        final Object objA = d.f15362a.a(value, 0);
        if (objA == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.J2
                public final Object invoke() {
                    return BrazeUser.setCustomAttribute$lambda$73$lambda$71(key, value);
                }
            }, 6, (Object) null);
            return false;
        }
        if (!(objA instanceof JSONObject) || !merge) {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new a0(this, strEnsureBrazeFieldLength, objA, null), 3, (Object) null);
            return true;
        }
        k kVarA = com.braze.models.outgoing.event.b.f14798g.a(strEnsureBrazeFieldLength, (JSONObject) objA);
        if (kVarA != null) {
            return ((r) this.brazeManager).a(kVarA);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.U2
            public final Object invoke() {
                return BrazeUser.setCustomAttribute$lambda$73$lambda$72(strEnsureBrazeFieldLength, objA);
            }
        }, 6, (Object) null);
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomAttributeArray(final String key, String[] values) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(key, "key");
        kotlin.jvm.internal.t.f(values, "values");
        try {
            if (!d.a(key, this.serverConfigStorageProvider.e())) {
                return false;
            }
            String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(key);
            kotlin.jvm.internal.t.f(values, "values");
            ArrayList arrayList = new ArrayList(values.length);
            for (String str : values) {
                arrayList.add(ValidationUtils.ensureBrazeFieldLength(str));
            }
            k kVarA = com.braze.models.outgoing.event.b.f14798g.a(strEnsureBrazeFieldLength, (String[]) arrayList.toArray(new String[0]));
            if (kVarA == null) {
                return false;
            }
            return ((r) this.brazeManager).a(kVarA);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.s3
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
        kotlin.jvm.internal.t.f(key, "key");
        try {
            brazeUser = this;
            str = key;
            try {
                return setCustomAttribute$default(brazeUser, str, Boolean.valueOf(value), false, 4, null);
            } catch (Exception e5) {
                e = e5;
                final String str2 = str;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.m3
                    public final Object invoke() {
                        return BrazeUser.setCustomUserAttribute$lambda$43(str2);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e6) {
            e = e6;
            brazeUser = this;
            str = key;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setDateOfBirth(int year, final Month month, int day) throws NoWhenBranchMatchedException {
        final int i5;
        final int i6;
        kotlin.jvm.internal.t.f(month, "month");
        try {
            i5 = year;
            i6 = day;
            try {
                Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new b0(this, DateTimeUtils.formatDate$default(DateTimeUtils.createDate$default(i5, month.getValue(), i6, 0, 0, 0, 56, null), BrazeDateFormat.SHORT, null, 2, null), null), 3, (Object) null);
                return true;
            } catch (Exception e5) {
                e = e5;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.a3
                    public final Object invoke() {
                        return BrazeUser.setDateOfBirth$lambda$18(i5, month, i6);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e6) {
            e = e6;
            i5 = year;
            i6 = day;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setEmail(final String email) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        String string;
        if (email != null) {
            try {
                if (Ua.s.i0(email)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.z2
                        public final Object invoke() {
                            return BrazeUser.setEmail$lambda$12();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e5) {
                e = e5;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.B2
                    public final Object invoke() {
                        return BrazeUser.setEmail$lambda$16(email);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        if (email != null) {
            int length = email.length() - 1;
            int i5 = 0;
            boolean z4 = false;
            while (i5 <= length) {
                boolean z5 = kotlin.jvm.internal.t.h(email.charAt(!z4 ? i5 : length), 32) <= 0;
                if (z4) {
                    if (!z5) {
                        break;
                    }
                    length--;
                } else if (z5) {
                    i5++;
                } else {
                    z4 = true;
                }
            }
            string = email.subSequence(i5, length + 1).toString();
        } else {
            string = null;
        }
        if (string != null && !ValidationUtils.isValidEmailAddress(string)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.A2
                public final Object invoke() {
                    return BrazeUser.setEmail$lambda$15$lambda$14(email);
                }
            }, 7, (Object) null);
            return false;
        }
        brazeUser = this;
        try {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new c0(brazeUser, string, null), 3, (Object) null);
            return true;
        } catch (Exception e6) {
            e = e6;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.B2
                public final Object invoke() {
                    return BrazeUser.setEmail$lambda$16(email);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setEmailNotificationSubscriptionType(final NotificationSubscriptionType emailNotificationSubscriptionType) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(emailNotificationSubscriptionType, "emailNotificationSubscriptionType");
        try {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new d0(this, emailNotificationSubscriptionType, null), 3, (Object) null);
            return true;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.N2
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
                if (Ua.s.i0(firstName)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.R2
                        public final Object invoke() {
                            return BrazeUser.setFirstName$lambda$8();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e5) {
                e = e5;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.S2
                    public final Object invoke() {
                        return BrazeUser.setFirstName$lambda$9(firstName);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new e0(brazeUser, firstName, null), 3, (Object) null);
            return true;
        } catch (Exception e6) {
            e = e6;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.S2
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
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new f0(this, gender, null), 3, (Object) null);
            return true;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.O2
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
                if (Ua.s.i0(homeCity)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.Y2
                        public final Object invoke() {
                            return BrazeUser.setHomeCity$lambda$21();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e5) {
                e = e5;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.Z2
                    public final Object invoke() {
                        return BrazeUser.setHomeCity$lambda$22(homeCity);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new g0(brazeUser, homeCity, null), 3, (Object) null);
            return true;
        } catch (Exception e6) {
            e = e6;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.Z2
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
                if (Ua.s.i0(language)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.P2
                        public final Object invoke() {
                            return BrazeUser.setLanguage$lambda$23();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e5) {
                e = e5;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.Q2
                    public final Object invoke() {
                        return BrazeUser.setLanguage$lambda$24(language);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new h0(brazeUser, language, null), 3, (Object) null);
            return true;
        } catch (Exception e6) {
            e = e6;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.Q2
                public final Object invoke() {
                    return BrazeUser.setLanguage$lambda$24(language);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setLastName(final String lastName) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        if (lastName != null) {
            try {
                if (Ua.s.i0(lastName)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.W2
                        public final Object invoke() {
                            return BrazeUser.setLastName$lambda$10();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e5) {
                e = e5;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.X2
                    public final Object invoke() {
                        return BrazeUser.setLastName$lambda$11(lastName);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        brazeUser = this;
        try {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new i0(brazeUser, lastName, null), 3, (Object) null);
            return true;
        } catch (Exception e6) {
            e = e6;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.X2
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
                if (Ua.s.i0(lineId)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.b3
                        public final Object invoke() {
                            return BrazeUser.setLineId$lambda$38();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e5) {
                e = e5;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.d3
                    public final Object invoke() {
                        return BrazeUser.setLineId$lambda$42(lineId);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        if (lineId != null) {
            int length = lineId.length() - 1;
            int i5 = 0;
            boolean z4 = false;
            while (i5 <= length) {
                boolean z5 = kotlin.jvm.internal.t.h(lineId.charAt(!z4 ? i5 : length), 32) <= 0;
                if (z4) {
                    if (!z5) {
                        break;
                    }
                    length--;
                } else if (z5) {
                    i5++;
                } else {
                    z4 = true;
                }
            }
            string = lineId.subSequence(i5, length + 1).toString();
        } else {
            string = null;
        }
        if (string != null && !ValidationUtils.isValidLineId(string)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.c3
                public final Object invoke() {
                    return BrazeUser.setLineId$lambda$41$lambda$40(string);
                }
            }, 6, (Object) null);
            return false;
        }
        brazeUser = this;
        try {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new j0(brazeUser, string, null), 3, (Object) null);
            return true;
        } catch (Exception e6) {
            e = e6;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.d3
                public final Object invoke() {
                    return BrazeUser.setLineId$lambda$42(lineId);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setLocationCustomAttribute(final String key, final double latitude, final double longitude) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(key, "key");
        try {
            if (!d.a(key, this.serverConfigStorageProvider.e())) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.K2
                    public final Object invoke() {
                        return BrazeUser.setLocationCustomAttribute$lambda$63();
                    }
                }, 6, (Object) null);
                return;
            }
            if (ValidationUtils.isValidLocation(latitude, longitude)) {
                k kVarA = com.braze.models.outgoing.event.b.f14798g.a(ValidationUtils.ensureBrazeFieldLength(key), latitude, longitude);
                if (kVarA != null) {
                    ((r) this.brazeManager).a(kVarA);
                    return;
                }
                return;
            }
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.L2
                    public final Object invoke() {
                        return BrazeUser.setLocationCustomAttribute$lambda$64(latitude, longitude);
                    }
                }, 6, (Object) null);
            } catch (Exception e5) {
                e = e5;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.M2
                    public final Object invoke() {
                        return BrazeUser.setLocationCustomAttribute$lambda$66(key, latitude, longitude);
                    }
                }, 4, (Object) null);
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setPhoneNumber(final String phoneNumber) throws NoWhenBranchMatchedException {
        BrazeUser brazeUser;
        final String string;
        if (phoneNumber != null) {
            try {
                if (Ua.s.i0(phoneNumber)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.n3
                        public final Object invoke() {
                            return BrazeUser.setPhoneNumber$lambda$33();
                        }
                    }, 6, (Object) null);
                    return false;
                }
            } catch (Exception e5) {
                e = e5;
                brazeUser = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.p3
                    public final Object invoke() {
                        return BrazeUser.setPhoneNumber$lambda$37(phoneNumber);
                    }
                }, 4, (Object) null);
                return false;
            }
        }
        if (phoneNumber != null) {
            int length = phoneNumber.length() - 1;
            int i5 = 0;
            boolean z4 = false;
            while (i5 <= length) {
                boolean z5 = kotlin.jvm.internal.t.h(phoneNumber.charAt(!z4 ? i5 : length), 32) <= 0;
                if (z4) {
                    if (!z5) {
                        break;
                    }
                    length--;
                } else if (z5) {
                    i5++;
                } else {
                    z4 = true;
                }
            }
            string = phoneNumber.subSequence(i5, length + 1).toString();
        } else {
            string = null;
        }
        if (string != null && !ValidationUtils.isValidPhoneNumber(string)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: C2.o3
                public final Object invoke() {
                    return BrazeUser.setPhoneNumber$lambda$36$lambda$35(string);
                }
            }, 6, (Object) null);
            return false;
        }
        brazeUser = this;
        try {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new k0(brazeUser, string, null), 3, (Object) null);
            return true;
        } catch (Exception e6) {
            e = e6;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.p3
                public final Object invoke() {
                    return BrazeUser.setPhoneNumber$lambda$37(phoneNumber);
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setPushNotificationSubscriptionType(final NotificationSubscriptionType pushNotificationSubscriptionType) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(pushNotificationSubscriptionType, "pushNotificationSubscriptionType");
        try {
            Xa.g.d(f.f14328a, (Ca.i) null, (L) null, new l0(this, pushNotificationSubscriptionType, null), 3, (Object) null);
            return true;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.e3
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
        kotlin.jvm.internal.t.f(key, "key");
        try {
            brazeUser = this;
            str = key;
            try {
                return setCustomAttribute$default(brazeUser, str, Integer.valueOf(value), false, 4, null);
            } catch (Exception e5) {
                e = e5;
                final String str2 = str;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.l3
                    public final Object invoke() {
                        return BrazeUser.setCustomUserAttribute$lambda$44(str2);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e6) {
            e = e6;
            brazeUser = this;
            str = key;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomUserAttribute(final String key, String value) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(key, "key");
        kotlin.jvm.internal.t.f(value, "value");
        try {
            return setCustomAttribute$default(this, key, value, false, 4, null);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.f3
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
        kotlin.jvm.internal.t.f(key, "key");
        try {
            brazeUser = this;
            str = key;
            try {
                return setCustomAttribute$default(brazeUser, str, Double.valueOf(value), false, 4, null);
            } catch (Exception e5) {
                e = e5;
                final String str2 = str;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeUser, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: C2.k3
                    public final Object invoke() {
                        return BrazeUser.setCustomUserAttribute$lambda$48(str2);
                    }
                }, 4, (Object) null);
                return false;
            }
        } catch (Exception e6) {
            e = e6;
            brazeUser = this;
            str = key;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setCustomUserAttribute(final String key, final JSONObject value, boolean merge) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(key, "key");
        kotlin.jvm.internal.t.f(value, "value");
        try {
            return setCustomAttribute(key, value, merge);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: C2.j3
                public final Object invoke() {
                    return BrazeUser.setCustomUserAttribute$lambda$49(key, value);
                }
            }, 4, (Object) null);
            return false;
        }
    }
}
