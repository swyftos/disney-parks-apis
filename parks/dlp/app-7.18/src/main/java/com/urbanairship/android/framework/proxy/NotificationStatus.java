package com.urbanairship.android.framework.proxy;

import ch.qos.logback.core.CoreConstants;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonExtensionsKt;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.push.PushNotificationStatus;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB?\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0011J\t\u0010\u0016\u001a\u00020\u000bHÆ\u0003J\t\u0010\u0017\u001a\u00020\u000bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u000bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\b\u0010#\u001a\u00020\u0003H\u0016J\t\u0010$\u001a\u00020\bHÖ\u0001R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/urbanairship/android/framework/proxy/NotificationStatus;", "Lcom/urbanairship/json/JsonSerializable;", "value", "Lcom/urbanairship/json/JsonValue;", "(Lcom/urbanairship/json/JsonValue;)V", "status", "Lcom/urbanairship/push/PushNotificationStatus;", "notificationPermissionStatus", "", "(Lcom/urbanairship/push/PushNotificationStatus;Ljava/lang/String;)V", "isUserNotificationsEnabled", "", "areNotificationsAllowed", "isPushPrivacyFeatureEnabled", "isPushTokenRegistered", "isUserOptedIn", "isOptedIn", "(ZZZZZZLjava/lang/String;)V", "getAreNotificationsAllowed", "()Z", "getNotificationPermissionStatus", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toJsonValue", "toString", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationStatus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationStatus.kt\ncom/urbanairship/android/framework/proxy/NotificationStatus\n+ 2 JsonExtensions.kt\ncom/urbanairship/json/JsonExtensionsKt\n*L\n1#1,50:1\n44#2,15:51\n44#2,15:66\n44#2,15:81\n44#2,15:96\n44#2,15:111\n44#2,15:126\n79#2,16:141\n*S KotlinDebug\n*F\n+ 1 NotificationStatus.kt\ncom/urbanairship/android/framework/proxy/NotificationStatus\n*L\n21#1:51,15\n22#1:66,15\n23#1:81,15\n24#1:96,15\n25#1:111,15\n26#1:126,15\n27#1:141,16\n*E\n"})
public final /* data */ class NotificationStatus implements JsonSerializable {
    private final boolean areNotificationsAllowed;
    private final boolean isOptedIn;
    private final boolean isPushPrivacyFeatureEnabled;
    private final boolean isPushTokenRegistered;
    private final boolean isUserNotificationsEnabled;
    private final boolean isUserOptedIn;
    private final String notificationPermissionStatus;

    public static /* synthetic */ NotificationStatus copy$default(NotificationStatus notificationStatus, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = notificationStatus.isUserNotificationsEnabled;
        }
        if ((i & 2) != 0) {
            z2 = notificationStatus.areNotificationsAllowed;
        }
        boolean z7 = z2;
        if ((i & 4) != 0) {
            z3 = notificationStatus.isPushPrivacyFeatureEnabled;
        }
        boolean z8 = z3;
        if ((i & 8) != 0) {
            z4 = notificationStatus.isPushTokenRegistered;
        }
        boolean z9 = z4;
        if ((i & 16) != 0) {
            z5 = notificationStatus.isUserOptedIn;
        }
        boolean z10 = z5;
        if ((i & 32) != 0) {
            z6 = notificationStatus.isOptedIn;
        }
        boolean z11 = z6;
        if ((i & 64) != 0) {
            str = notificationStatus.notificationPermissionStatus;
        }
        return notificationStatus.copy(z, z7, z8, z9, z10, z11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsUserNotificationsEnabled() {
        return this.isUserNotificationsEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAreNotificationsAllowed() {
        return this.areNotificationsAllowed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsPushPrivacyFeatureEnabled() {
        return this.isPushPrivacyFeatureEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsPushTokenRegistered() {
        return this.isPushTokenRegistered;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsUserOptedIn() {
        return this.isUserOptedIn;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOptedIn() {
        return this.isOptedIn;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNotificationPermissionStatus() {
        return this.notificationPermissionStatus;
    }

    @NotNull
    public final NotificationStatus copy(boolean isUserNotificationsEnabled, boolean areNotificationsAllowed, boolean isPushPrivacyFeatureEnabled, boolean isPushTokenRegistered, boolean isUserOptedIn, boolean isOptedIn, @Nullable String notificationPermissionStatus) {
        return new NotificationStatus(isUserNotificationsEnabled, areNotificationsAllowed, isPushPrivacyFeatureEnabled, isPushTokenRegistered, isUserOptedIn, isOptedIn, notificationPermissionStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationStatus)) {
            return false;
        }
        NotificationStatus notificationStatus = (NotificationStatus) other;
        return this.isUserNotificationsEnabled == notificationStatus.isUserNotificationsEnabled && this.areNotificationsAllowed == notificationStatus.areNotificationsAllowed && this.isPushPrivacyFeatureEnabled == notificationStatus.isPushPrivacyFeatureEnabled && this.isPushTokenRegistered == notificationStatus.isPushTokenRegistered && this.isUserOptedIn == notificationStatus.isUserOptedIn && this.isOptedIn == notificationStatus.isOptedIn && Intrinsics.areEqual(this.notificationPermissionStatus, notificationStatus.notificationPermissionStatus);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Boolean.hashCode(this.isUserNotificationsEnabled) * 31) + Boolean.hashCode(this.areNotificationsAllowed)) * 31) + Boolean.hashCode(this.isPushPrivacyFeatureEnabled)) * 31) + Boolean.hashCode(this.isPushTokenRegistered)) * 31) + Boolean.hashCode(this.isUserOptedIn)) * 31) + Boolean.hashCode(this.isOptedIn)) * 31;
        String str = this.notificationPermissionStatus;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "NotificationStatus(isUserNotificationsEnabled=" + this.isUserNotificationsEnabled + ", areNotificationsAllowed=" + this.areNotificationsAllowed + ", isPushPrivacyFeatureEnabled=" + this.isPushPrivacyFeatureEnabled + ", isPushTokenRegistered=" + this.isPushTokenRegistered + ", isUserOptedIn=" + this.isUserOptedIn + ", isOptedIn=" + this.isOptedIn + ", notificationPermissionStatus=" + this.notificationPermissionStatus + ")";
    }

    public NotificationStatus(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, @Nullable String str) {
        this.isUserNotificationsEnabled = z;
        this.areNotificationsAllowed = z2;
        this.isPushPrivacyFeatureEnabled = z3;
        this.isPushTokenRegistered = z4;
        this.isUserOptedIn = z5;
        this.isOptedIn = z6;
        this.notificationPermissionStatus = str;
    }

    public final boolean isUserNotificationsEnabled() {
        return this.isUserNotificationsEnabled;
    }

    public final boolean getAreNotificationsAllowed() {
        return this.areNotificationsAllowed;
    }

    public final boolean isPushPrivacyFeatureEnabled() {
        return this.isPushPrivacyFeatureEnabled;
    }

    public final boolean isPushTokenRegistered() {
        return this.isPushTokenRegistered;
    }

    public final boolean isUserOptedIn() {
        return this.isUserOptedIn;
    }

    public final boolean isOptedIn() {
        return this.isOptedIn;
    }

    @Nullable
    public final String getNotificationPermissionStatus() {
        return this.notificationPermissionStatus;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
    /* JADX WARN: Code duplicated, block: B:100:0x026d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0270  */
    /* JADX WARN: Code duplicated, block: B:103:0x0276  */
    /* JADX WARN: Code duplicated, block: B:105:0x0280  */
    /* JADX WARN: Code duplicated, block: B:107:0x0286  */
    /* JADX WARN: Code duplicated, block: B:108:0x0289  */
    /* JADX WARN: Code duplicated, block: B:110:0x028f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0299  */
    /* JADX WARN: Code duplicated, block: B:114:0x029f  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:124:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:126:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:131:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:134:0x0303  */
    /* JADX WARN: Code duplicated, block: B:136:0x030f  */
    /* JADX WARN: Code duplicated, block: B:137:0x031d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0327  */
    /* JADX WARN: Code duplicated, block: B:140:0x0339  */
    /* JADX WARN: Code duplicated, block: B:142:0x0345  */
    /* JADX WARN: Code duplicated, block: B:143:0x0353  */
    /* JADX WARN: Code duplicated, block: B:145:0x035f  */
    /* JADX WARN: Code duplicated, block: B:146:0x036c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0376  */
    /* JADX WARN: Code duplicated, block: B:149:0x0382  */
    /* JADX WARN: Code duplicated, block: B:151:0x038d  */
    /* JADX WARN: Code duplicated, block: B:152:0x039c  */
    /* JADX WARN: Code duplicated, block: B:154:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:156:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:157:0x03af  */
    /* JADX WARN: Code duplicated, block: B:159:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:161:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:163:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:164:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:168:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:170:0x03de  */
    /* JADX WARN: Code duplicated, block: B:173:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:175:0x0401  */
    /* JADX WARN: Code duplicated, block: B:177:0x0407  */
    /* JADX WARN: Code duplicated, block: B:178:0x040b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0411  */
    /* JADX WARN: Code duplicated, block: B:182:0x041b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0421  */
    /* JADX WARN: Code duplicated, block: B:185:0x0425  */
    /* JADX WARN: Code duplicated, block: B:187:0x042b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0437  */
    /* JADX WARN: Code duplicated, block: B:190:0x0442  */
    /* JADX WARN: Code duplicated, block: B:192:0x044e  */
    /* JADX WARN: Code duplicated, block: B:193:0x045c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0466  */
    /* JADX WARN: Code duplicated, block: B:196:0x0478  */
    /* JADX WARN: Code duplicated, block: B:198:0x0484  */
    /* JADX WARN: Code duplicated, block: B:199:0x0492  */
    /* JADX WARN: Code duplicated, block: B:201:0x049e  */
    /* JADX WARN: Code duplicated, block: B:202:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:204:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:205:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:207:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:208:0x04db  */
    /* JADX WARN: Code duplicated, block: B:210:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:212:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:213:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:215:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:217:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:219:0x0504  */
    /* JADX WARN: Code duplicated, block: B:220:0x0507  */
    /* JADX WARN: Code duplicated, block: B:222:0x050d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0517  */
    /* JADX WARN: Code duplicated, block: B:226:0x051d  */
    /* JADX WARN: Code duplicated, block: B:229:0x0532  */
    /* JADX WARN: Code duplicated, block: B:231:0x0540  */
    /* JADX WARN: Code duplicated, block: B:233:0x0546  */
    /* JADX WARN: Code duplicated, block: B:234:0x054a  */
    /* JADX WARN: Code duplicated, block: B:236:0x0550  */
    /* JADX WARN: Code duplicated, block: B:238:0x055a  */
    /* JADX WARN: Code duplicated, block: B:240:0x0560  */
    /* JADX WARN: Code duplicated, block: B:241:0x0564  */
    /* JADX WARN: Code duplicated, block: B:243:0x056a  */
    /* JADX WARN: Code duplicated, block: B:245:0x0576  */
    /* JADX WARN: Code duplicated, block: B:246:0x0581  */
    /* JADX WARN: Code duplicated, block: B:248:0x058d  */
    /* JADX WARN: Code duplicated, block: B:249:0x059b  */
    /* JADX WARN: Code duplicated, block: B:251:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:252:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:254:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:255:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:257:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:258:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:260:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:261:0x0600  */
    /* JADX WARN: Code duplicated, block: B:263:0x060b  */
    /* JADX WARN: Code duplicated, block: B:264:0x061a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0624  */
    /* JADX WARN: Code duplicated, block: B:268:0x062a  */
    /* JADX WARN: Code duplicated, block: B:269:0x062d  */
    /* JADX WARN: Code duplicated, block: B:271:0x0633  */
    /* JADX WARN: Code duplicated, block: B:273:0x063d  */
    /* JADX WARN: Code duplicated, block: B:275:0x0643  */
    /* JADX WARN: Code duplicated, block: B:276:0x0646  */
    /* JADX WARN: Code duplicated, block: B:278:0x064c  */
    /* JADX WARN: Code duplicated, block: B:280:0x0656  */
    /* JADX WARN: Code duplicated, block: B:282:0x065c  */
    /* JADX WARN: Code duplicated, block: B:285:0x0671  */
    /* JADX WARN: Code duplicated, block: B:287:0x067f  */
    /* JADX WARN: Code duplicated, block: B:289:0x0685  */
    /* JADX WARN: Code duplicated, block: B:290:0x0689  */
    /* JADX WARN: Code duplicated, block: B:292:0x068f  */
    /* JADX WARN: Code duplicated, block: B:294:0x0699  */
    /* JADX WARN: Code duplicated, block: B:296:0x069f  */
    /* JADX WARN: Code duplicated, block: B:297:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:299:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:301:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:302:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:304:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:305:0x06da  */
    /* JADX WARN: Code duplicated, block: B:307:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:308:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:310:0x0702  */
    /* JADX WARN: Code duplicated, block: B:311:0x0710  */
    /* JADX WARN: Code duplicated, block: B:313:0x071c  */
    /* JADX WARN: Code duplicated, block: B:314:0x0729  */
    /* JADX WARN: Code duplicated, block: B:316:0x0733  */
    /* JADX WARN: Code duplicated, block: B:317:0x073f  */
    /* JADX WARN: Code duplicated, block: B:319:0x074a  */
    /* JADX WARN: Code duplicated, block: B:320:0x0759  */
    /* JADX WARN: Code duplicated, block: B:322:0x0763  */
    /* JADX WARN: Code duplicated, block: B:324:0x0769  */
    /* JADX WARN: Code duplicated, block: B:325:0x076c  */
    /* JADX WARN: Code duplicated, block: B:327:0x0772  */
    /* JADX WARN: Code duplicated, block: B:329:0x077c  */
    /* JADX WARN: Code duplicated, block: B:331:0x0782  */
    /* JADX WARN: Code duplicated, block: B:332:0x0785  */
    /* JADX WARN: Code duplicated, block: B:334:0x078b  */
    /* JADX WARN: Code duplicated, block: B:336:0x0795  */
    /* JADX WARN: Code duplicated, block: B:338:0x079b  */
    /* JADX WARN: Code duplicated, block: B:341:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:343:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:351:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:352:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:354:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:355:0x0808  */
    /* JADX WARN: Code duplicated, block: B:357:0x0814  */
    /* JADX WARN: Code duplicated, block: B:358:0x0823  */
    /* JADX WARN: Code duplicated, block: B:360:0x082f  */
    /* JADX WARN: Code duplicated, block: B:361:0x083d  */
    /* JADX WARN: Code duplicated, block: B:363:0x0849  */
    /* JADX WARN: Code duplicated, block: B:364:0x0856  */
    /* JADX WARN: Code duplicated, block: B:372:0x0890  */
    /* JADX WARN: Code duplicated, block: B:373:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:375:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:376:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:378:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:379:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:381:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:384:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:386:0x0900  */
    /* JADX WARN: Code duplicated, block: B:388:0x0906  */
    /* JADX WARN: Code duplicated, block: B:390:0x092a  */
    /* JADX WARN: Code duplicated, block: B:392:0x0944  */
    /* JADX WARN: Code duplicated, block: B:394:0x094a  */
    /* JADX WARN: Code duplicated, block: B:396:0x096e  */
    /* JADX WARN: Code duplicated, block: B:398:0x0988  */
    /* JADX WARN: Code duplicated, block: B:400:0x098e  */
    /* JADX WARN: Code duplicated, block: B:402:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:404:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:406:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:408:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:410:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:412:0x0a16  */
    /* JADX WARN: Code duplicated, block: B:414:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0175  */
    /* JADX WARN: Code duplicated, block: B:63:0x0183  */
    /* JADX WARN: Code duplicated, block: B:65:0x0189  */
    /* JADX WARN: Code duplicated, block: B:66:0x018d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0193  */
    /* JADX WARN: Code duplicated, block: B:70:0x019d  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01de  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x0206  */
    /* JADX WARN: Code duplicated, block: B:87:0x0214  */
    /* JADX WARN: Code duplicated, block: B:89:0x0220  */
    /* JADX WARN: Code duplicated, block: B:90:0x022d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0237  */
    /* JADX WARN: Code duplicated, block: B:93:0x0243  */
    /* JADX WARN: Code duplicated, block: B:95:0x024e  */
    /* JADX WARN: Code duplicated, block: B:96:0x025d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0267  */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Instruction removed from duplicated block: B:384:0x08dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:388:0x0906, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:390:0x092a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:394:0x094a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:396:0x096e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:400:0x098e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:402:0x09b2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:406:0x09d2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:408:0x09f6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:412:0x0a16, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:414:0x0a3a, please report this as an issue */
    public NotificationStatus(@NotNull JsonValue jsonValue) throws JsonException {
        String str;
        Boolean boolValueOf;
        boolean zBooleanValue;
        JsonValue jsonValue2;
        KClass orCreateKotlinClass;
        Boolean jsonValue3;
        Boolean boolValueOf2;
        JsonMap jsonMapOptMap;
        JsonList jsonListOptList;
        Object objOptString;
        boolean zBooleanValue2;
        JsonValue jsonValue4;
        KClass orCreateKotlinClass2;
        Boolean jsonValue5;
        Boolean boolValueOf3;
        JsonMap jsonMapOptMap2;
        JsonList jsonListOptList2;
        Object objOptString2;
        boolean zBooleanValue3;
        JsonValue jsonValue6;
        KClass orCreateKotlinClass3;
        Boolean jsonValue7;
        Boolean boolValueOf4;
        JsonMap jsonMapOptMap3;
        JsonList jsonListOptList3;
        Object objOptString3;
        boolean zBooleanValue4;
        JsonValue jsonValue8;
        KClass orCreateKotlinClass4;
        Boolean jsonValue9;
        Boolean boolValueOf5;
        JsonMap jsonMapOptMap4;
        JsonList jsonListOptList4;
        Object objOptString4;
        boolean zBooleanValue5;
        JsonValue jsonValue10;
        KClass orCreateKotlinClass5;
        Boolean jsonValue11;
        Boolean boolValueOf6;
        JsonMap jsonMapOptMap5;
        JsonList jsonListOptList5;
        Object objOptString5;
        JsonValue jsonValue12;
        KClass orCreateKotlinClass6;
        String jsonValue13;
        Object objOptString6;
        Object objOptString7;
        Object objOptString8;
        Object objOptString9;
        Object objOptString10;
        Intrinsics.checkNotNullParameter(jsonValue, "value");
        JsonMap jsonMapRequireMap = jsonValue.requireMap();
        Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap, "requireMap(...)");
        JsonValue jsonValue14 = jsonMapRequireMap.get("isUserNotificationsEnabled");
        if (jsonValue14 == null) {
            throw new JsonException("Missing required field: 'isUserNotificationsEnabled" + CoreConstants.SINGLE_QUOTE_CHAR);
        }
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(String.class))) {
            Object objOptString11 = jsonValue14.optString();
            if (objOptString11 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
            boolValueOf = (Boolean) objOptString11;
        } else {
            if (!Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    boolValueOf = Boolean.valueOf(jsonValue14.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    str = "null cannot be cast to non-null type kotlin.Boolean";
                    boolValueOf = (Boolean) Long.valueOf(jsonValue14.getLong(0L));
                } else {
                    str = "null cannot be cast to non-null type kotlin.Boolean";
                    if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        boolValueOf = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue14.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        boolValueOf = (Boolean) Double.valueOf(jsonValue14.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        boolValueOf = (Boolean) Float.valueOf(jsonValue14.getFloat(0.0f));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(Integer.class))) {
                        boolValueOf = (Boolean) Integer.valueOf(jsonValue14.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        boolValueOf = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue14.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        JsonList jsonListOptList6 = jsonValue14.optList();
                        if (jsonListOptList6 == null) {
                            throw new NullPointerException(str);
                        }
                        boolValueOf = (Boolean) jsonListOptList6;
                    } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        JsonMap jsonMapOptMap6 = jsonValue14.optMap();
                        if (jsonMapOptMap6 == null) {
                            throw new NullPointerException(str);
                        }
                        boolValueOf = (Boolean) jsonMapOptMap6;
                    } else {
                        if (!Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'isUserNotificationsEnabled" + CoreConstants.SINGLE_QUOTE_CHAR);
                        }
                        Boolean jsonValue15 = jsonValue14.toJsonValue();
                        if (jsonValue15 == null) {
                            throw new NullPointerException(str);
                        }
                        boolValueOf = jsonValue15;
                    }
                }
                zBooleanValue = boolValueOf.booleanValue();
                JsonMap jsonMapRequireMap2 = jsonValue.requireMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap2, "requireMap(...)");
                jsonValue2 = jsonMapRequireMap2.get("areNotificationsAllowed");
                if (jsonValue2 != null) {
                    throw new JsonException("Missing required field: 'areNotificationsAllowed" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    objOptString10 = jsonValue2.optString();
                    if (objOptString10 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf2 = (Boolean) objOptString10;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    objOptString = jsonValue2.optString();
                    if (objOptString != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf2 = (Boolean) objOptString;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    boolValueOf2 = Boolean.valueOf(jsonValue2.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    boolValueOf2 = (Boolean) Long.valueOf(jsonValue2.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    boolValueOf2 = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue2.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    boolValueOf2 = (Boolean) Double.valueOf(jsonValue2.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    boolValueOf2 = (Boolean) Float.valueOf(jsonValue2.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    boolValueOf2 = (Boolean) Integer.valueOf(jsonValue2.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    boolValueOf2 = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue2.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonListOptList = jsonValue2.optList();
                    if (jsonListOptList != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf2 = (Boolean) jsonListOptList;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap = jsonValue2.optMap();
                    if (jsonMapOptMap != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf2 = (Boolean) jsonMapOptMap;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'areNotificationsAllowed" + CoreConstants.SINGLE_QUOTE_CHAR);
                    }
                    jsonValue3 = jsonValue2.toJsonValue();
                    if (jsonValue3 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf2 = jsonValue3;
                }
                zBooleanValue2 = boolValueOf2.booleanValue();
                JsonMap jsonMapRequireMap3 = jsonValue.requireMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap3, "requireMap(...)");
                jsonValue4 = jsonMapRequireMap3.get("isPushPrivacyFeatureEnabled");
                if (jsonValue4 != null) {
                    throw new JsonException("Missing required field: 'isPushPrivacyFeatureEnabled" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Boolean.class);
                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                    objOptString9 = jsonValue4.optString();
                    if (objOptString9 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf3 = (Boolean) objOptString9;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    objOptString2 = jsonValue4.optString();
                    if (objOptString2 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf3 = (Boolean) objOptString2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    boolValueOf3 = Boolean.valueOf(jsonValue4.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    boolValueOf3 = (Boolean) Long.valueOf(jsonValue4.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    boolValueOf3 = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue4.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    boolValueOf3 = (Boolean) Double.valueOf(jsonValue4.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    boolValueOf3 = (Boolean) Float.valueOf(jsonValue4.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    boolValueOf3 = (Boolean) Integer.valueOf(jsonValue4.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    boolValueOf3 = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue4.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonListOptList2 = jsonValue4.optList();
                    if (jsonListOptList2 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf3 = (Boolean) jsonListOptList2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap2 = jsonValue4.optMap();
                    if (jsonMapOptMap2 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf3 = (Boolean) jsonMapOptMap2;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'isPushPrivacyFeatureEnabled" + CoreConstants.SINGLE_QUOTE_CHAR);
                    }
                    jsonValue5 = jsonValue4.toJsonValue();
                    if (jsonValue5 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf3 = jsonValue5;
                }
                zBooleanValue3 = boolValueOf3.booleanValue();
                JsonMap jsonMapRequireMap4 = jsonValue.requireMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap4, "requireMap(...)");
                jsonValue6 = jsonMapRequireMap4.get("isPushTokenRegistered");
                if (jsonValue6 != null) {
                    throw new JsonException("Missing required field: 'isPushTokenRegistered" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Boolean.class);
                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                    objOptString8 = jsonValue6.optString();
                    if (objOptString8 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf4 = (Boolean) objOptString8;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    objOptString3 = jsonValue6.optString();
                    if (objOptString3 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf4 = (Boolean) objOptString3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    boolValueOf4 = Boolean.valueOf(jsonValue6.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    boolValueOf4 = (Boolean) Long.valueOf(jsonValue6.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    boolValueOf4 = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    boolValueOf4 = (Boolean) Double.valueOf(jsonValue6.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    boolValueOf4 = (Boolean) Float.valueOf(jsonValue6.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    boolValueOf4 = (Boolean) Integer.valueOf(jsonValue6.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    boolValueOf4 = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonListOptList3 = jsonValue6.optList();
                    if (jsonListOptList3 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf4 = (Boolean) jsonListOptList3;
                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap3 = jsonValue6.optMap();
                    if (jsonMapOptMap3 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf4 = (Boolean) jsonMapOptMap3;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'isPushTokenRegistered" + CoreConstants.SINGLE_QUOTE_CHAR);
                    }
                    jsonValue7 = jsonValue6.toJsonValue();
                    if (jsonValue7 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf4 = jsonValue7;
                }
                zBooleanValue4 = boolValueOf4.booleanValue();
                JsonMap jsonMapRequireMap5 = jsonValue.requireMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap5, "requireMap(...)");
                jsonValue8 = jsonMapRequireMap5.get("isUserOptedIn");
                if (jsonValue8 != null) {
                    throw new JsonException("Missing required field: 'isUserOptedIn" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Boolean.class);
                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                    objOptString7 = jsonValue8.optString();
                    if (objOptString7 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf5 = (Boolean) objOptString7;
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    objOptString4 = jsonValue8.optString();
                    if (objOptString4 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf5 = (Boolean) objOptString4;
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    boolValueOf5 = Boolean.valueOf(jsonValue8.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    boolValueOf5 = (Boolean) Long.valueOf(jsonValue8.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    boolValueOf5 = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    boolValueOf5 = (Boolean) Double.valueOf(jsonValue8.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    boolValueOf5 = (Boolean) Float.valueOf(jsonValue8.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    boolValueOf5 = (Boolean) Integer.valueOf(jsonValue8.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    boolValueOf5 = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonListOptList4 = jsonValue8.optList();
                    if (jsonListOptList4 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf5 = (Boolean) jsonListOptList4;
                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap4 = jsonValue8.optMap();
                    if (jsonMapOptMap4 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf5 = (Boolean) jsonMapOptMap4;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'isUserOptedIn" + CoreConstants.SINGLE_QUOTE_CHAR);
                    }
                    jsonValue9 = jsonValue8.toJsonValue();
                    if (jsonValue9 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf5 = jsonValue9;
                }
                zBooleanValue5 = boolValueOf5.booleanValue();
                JsonMap jsonMapRequireMap6 = jsonValue.requireMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap6, "requireMap(...)");
                jsonValue10 = jsonMapRequireMap6.get("isOptedIn");
                if (jsonValue10 != null) {
                    throw new JsonException("Missing required field: 'isOptedIn" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Boolean.class);
                if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                    objOptString6 = jsonValue10.optString();
                    if (objOptString6 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf6 = (Boolean) objOptString6;
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                    objOptString5 = jsonValue10.optString();
                    if (objOptString5 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf6 = (Boolean) objOptString5;
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                    boolValueOf6 = Boolean.valueOf(jsonValue10.getBoolean(false));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    boolValueOf6 = (Boolean) Long.valueOf(jsonValue10.getLong(0L));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(ULong.class))) {
                    boolValueOf6 = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue10.getLong(0L)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    boolValueOf6 = (Boolean) Double.valueOf(jsonValue10.getDouble(0.0d));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    boolValueOf6 = (Boolean) Float.valueOf(jsonValue10.getFloat(0.0f));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Integer.class))) {
                    boolValueOf6 = (Boolean) Integer.valueOf(jsonValue10.getInt(0));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(UInt.class))) {
                    boolValueOf6 = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue10.getInt(0)));
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                    jsonListOptList5 = jsonValue10.optList();
                    if (jsonListOptList5 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf6 = (Boolean) jsonListOptList5;
                } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                    jsonMapOptMap5 = jsonValue10.optMap();
                    if (jsonMapOptMap5 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf6 = (Boolean) jsonMapOptMap5;
                } else {
                    if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                        throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'isOptedIn" + CoreConstants.SINGLE_QUOTE_CHAR);
                    }
                    jsonValue11 = jsonValue10.toJsonValue();
                    if (jsonValue11 != null) {
                        throw new NullPointerException(str);
                    }
                    boolValueOf6 = jsonValue11;
                }
                boolean zBooleanValue6 = boolValueOf6.booleanValue();
                JsonMap jsonMapRequireMap7 = jsonValue.requireMap();
                Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap7, "requireMap(...)");
                jsonValue12 = jsonMapRequireMap7.get("notificationPermissionStatus");
                if (jsonValue12 == null) {
                    jsonValue13 = null;
                } else {
                    orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(String.class);
                    if (!Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class)) || Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        jsonValue13 = jsonValue12.optString();
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                        jsonValue13 = (String) Boolean.valueOf(jsonValue12.getBoolean(false));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                        jsonValue13 = (String) Long.valueOf(jsonValue12.getLong(0L));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(ULong.class))) {
                        jsonValue13 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue12.getLong(0L)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        jsonValue13 = (String) Double.valueOf(jsonValue12.getDouble(0.0d));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        jsonValue13 = (String) Float.valueOf(jsonValue12.getFloat(0.0f));
                    } else if (!Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Integer.class)) || Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                        jsonValue13 = (String) Integer.valueOf(jsonValue12.getInt(0));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(UInt.class))) {
                        jsonValue13 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue12.getInt(0)));
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                        jsonValue13 = (String) jsonValue12.optList();
                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                        jsonValue13 = (String) jsonValue12.optMap();
                    } else {
                        if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                            throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'notificationPermissionStatus" + CoreConstants.SINGLE_QUOTE_CHAR);
                        }
                        jsonValue13 = jsonValue12.toJsonValue();
                    }
                }
                this(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue6, jsonValue13);
            }
            Object objOptString12 = jsonValue14.optString();
            if (objOptString12 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
            boolValueOf = (Boolean) objOptString12;
        }
        str = "null cannot be cast to non-null type kotlin.Boolean";
        zBooleanValue = boolValueOf.booleanValue();
        JsonMap jsonMapRequireMap8 = jsonValue.requireMap();
        Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap8, "requireMap(...)");
        jsonValue2 = jsonMapRequireMap8.get("areNotificationsAllowed");
        if (jsonValue2 != null) {
            throw new JsonException("Missing required field: 'areNotificationsAllowed" + CoreConstants.SINGLE_QUOTE_CHAR);
        }
        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            objOptString10 = jsonValue2.optString();
            if (objOptString10 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf2 = (Boolean) objOptString10;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            objOptString = jsonValue2.optString();
            if (objOptString != null) {
                throw new NullPointerException(str);
            }
            boolValueOf2 = (Boolean) objOptString;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            boolValueOf2 = Boolean.valueOf(jsonValue2.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            boolValueOf2 = (Boolean) Long.valueOf(jsonValue2.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(ULong.class))) {
            boolValueOf2 = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue2.getLong(0L)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            boolValueOf2 = (Boolean) Double.valueOf(jsonValue2.getDouble(0.0d));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            boolValueOf2 = (Boolean) Float.valueOf(jsonValue2.getFloat(0.0f));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.class))) {
            boolValueOf2 = (Boolean) Integer.valueOf(jsonValue2.getInt(0));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(UInt.class))) {
            boolValueOf2 = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue2.getInt(0)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            jsonListOptList = jsonValue2.optList();
            if (jsonListOptList != null) {
                throw new NullPointerException(str);
            }
            boolValueOf2 = (Boolean) jsonListOptList;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            jsonMapOptMap = jsonValue2.optMap();
            if (jsonMapOptMap != null) {
                throw new NullPointerException(str);
            }
            boolValueOf2 = (Boolean) jsonMapOptMap;
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'areNotificationsAllowed" + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            jsonValue3 = jsonValue2.toJsonValue();
            if (jsonValue3 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf2 = jsonValue3;
        }
        zBooleanValue2 = boolValueOf2.booleanValue();
        JsonMap jsonMapRequireMap9 = jsonValue.requireMap();
        Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap9, "requireMap(...)");
        jsonValue4 = jsonMapRequireMap9.get("isPushPrivacyFeatureEnabled");
        if (jsonValue4 != null) {
            throw new JsonException("Missing required field: 'isPushPrivacyFeatureEnabled" + CoreConstants.SINGLE_QUOTE_CHAR);
        }
        orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
            objOptString9 = jsonValue4.optString();
            if (objOptString9 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf3 = (Boolean) objOptString9;
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            objOptString2 = jsonValue4.optString();
            if (objOptString2 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf3 = (Boolean) objOptString2;
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            boolValueOf3 = Boolean.valueOf(jsonValue4.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            boolValueOf3 = (Boolean) Long.valueOf(jsonValue4.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(ULong.class))) {
            boolValueOf3 = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue4.getLong(0L)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            boolValueOf3 = (Boolean) Double.valueOf(jsonValue4.getDouble(0.0d));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            boolValueOf3 = (Boolean) Float.valueOf(jsonValue4.getFloat(0.0f));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.class))) {
            boolValueOf3 = (Boolean) Integer.valueOf(jsonValue4.getInt(0));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(UInt.class))) {
            boolValueOf3 = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue4.getInt(0)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            jsonListOptList2 = jsonValue4.optList();
            if (jsonListOptList2 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf3 = (Boolean) jsonListOptList2;
        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            jsonMapOptMap2 = jsonValue4.optMap();
            if (jsonMapOptMap2 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf3 = (Boolean) jsonMapOptMap2;
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'isPushPrivacyFeatureEnabled" + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            jsonValue5 = jsonValue4.toJsonValue();
            if (jsonValue5 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf3 = jsonValue5;
        }
        zBooleanValue3 = boolValueOf3.booleanValue();
        JsonMap jsonMapRequireMap10 = jsonValue.requireMap();
        Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap10, "requireMap(...)");
        jsonValue6 = jsonMapRequireMap10.get("isPushTokenRegistered");
        if (jsonValue6 != null) {
            throw new JsonException("Missing required field: 'isPushTokenRegistered" + CoreConstants.SINGLE_QUOTE_CHAR);
        }
        orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
            objOptString8 = jsonValue6.optString();
            if (objOptString8 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf4 = (Boolean) objOptString8;
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            objOptString3 = jsonValue6.optString();
            if (objOptString3 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf4 = (Boolean) objOptString3;
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            boolValueOf4 = Boolean.valueOf(jsonValue6.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            boolValueOf4 = (Boolean) Long.valueOf(jsonValue6.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(ULong.class))) {
            boolValueOf4 = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue6.getLong(0L)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            boolValueOf4 = (Boolean) Double.valueOf(jsonValue6.getDouble(0.0d));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            boolValueOf4 = (Boolean) Float.valueOf(jsonValue6.getFloat(0.0f));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(Integer.class))) {
            boolValueOf4 = (Boolean) Integer.valueOf(jsonValue6.getInt(0));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(UInt.class))) {
            boolValueOf4 = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue6.getInt(0)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            jsonListOptList3 = jsonValue6.optList();
            if (jsonListOptList3 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf4 = (Boolean) jsonListOptList3;
        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            jsonMapOptMap3 = jsonValue6.optMap();
            if (jsonMapOptMap3 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf4 = (Boolean) jsonMapOptMap3;
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'isPushTokenRegistered" + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            jsonValue7 = jsonValue6.toJsonValue();
            if (jsonValue7 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf4 = jsonValue7;
        }
        zBooleanValue4 = boolValueOf4.booleanValue();
        JsonMap jsonMapRequireMap11 = jsonValue.requireMap();
        Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap11, "requireMap(...)");
        jsonValue8 = jsonMapRequireMap11.get("isUserOptedIn");
        if (jsonValue8 != null) {
            throw new JsonException("Missing required field: 'isUserOptedIn" + CoreConstants.SINGLE_QUOTE_CHAR);
        }
        orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
            objOptString7 = jsonValue8.optString();
            if (objOptString7 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf5 = (Boolean) objOptString7;
        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            objOptString4 = jsonValue8.optString();
            if (objOptString4 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf5 = (Boolean) objOptString4;
        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            boolValueOf5 = Boolean.valueOf(jsonValue8.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            boolValueOf5 = (Boolean) Long.valueOf(jsonValue8.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(ULong.class))) {
            boolValueOf5 = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue8.getLong(0L)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            boolValueOf5 = (Boolean) Double.valueOf(jsonValue8.getDouble(0.0d));
        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            boolValueOf5 = (Boolean) Float.valueOf(jsonValue8.getFloat(0.0f));
        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(Integer.class))) {
            boolValueOf5 = (Boolean) Integer.valueOf(jsonValue8.getInt(0));
        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(UInt.class))) {
            boolValueOf5 = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue8.getInt(0)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            jsonListOptList4 = jsonValue8.optList();
            if (jsonListOptList4 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf5 = (Boolean) jsonListOptList4;
        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            jsonMapOptMap4 = jsonValue8.optMap();
            if (jsonMapOptMap4 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf5 = (Boolean) jsonMapOptMap4;
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'isUserOptedIn" + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            jsonValue9 = jsonValue8.toJsonValue();
            if (jsonValue9 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf5 = jsonValue9;
        }
        zBooleanValue5 = boolValueOf5.booleanValue();
        JsonMap jsonMapRequireMap12 = jsonValue.requireMap();
        Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap12, "requireMap(...)");
        jsonValue10 = jsonMapRequireMap12.get("isOptedIn");
        if (jsonValue10 != null) {
            throw new JsonException("Missing required field: 'isOptedIn" + CoreConstants.SINGLE_QUOTE_CHAR);
        }
        orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
            objOptString6 = jsonValue10.optString();
            if (objOptString6 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf6 = (Boolean) objOptString6;
        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
            objOptString5 = jsonValue10.optString();
            if (objOptString5 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf6 = (Boolean) objOptString5;
        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            boolValueOf6 = Boolean.valueOf(jsonValue10.getBoolean(false));
        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            boolValueOf6 = (Boolean) Long.valueOf(jsonValue10.getLong(0L));
        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(ULong.class))) {
            boolValueOf6 = (Boolean) ULong.box-impl(ULong.constructor-impl(jsonValue10.getLong(0L)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            boolValueOf6 = (Boolean) Double.valueOf(jsonValue10.getDouble(0.0d));
        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            boolValueOf6 = (Boolean) Float.valueOf(jsonValue10.getFloat(0.0f));
        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(Integer.class))) {
            boolValueOf6 = (Boolean) Integer.valueOf(jsonValue10.getInt(0));
        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(UInt.class))) {
            boolValueOf6 = (Boolean) UInt.box-impl(UInt.constructor-impl(jsonValue10.getInt(0)));
        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonList.class))) {
            jsonListOptList5 = jsonValue10.optList();
            if (jsonListOptList5 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf6 = (Boolean) jsonListOptList5;
        } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
            jsonMapOptMap5 = jsonValue10.optMap();
            if (jsonMapOptMap5 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf6 = (Boolean) jsonMapOptMap5;
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                throw new JsonException("Invalid type '" + Boolean.class.getSimpleName() + "' for field 'isOptedIn" + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            jsonValue11 = jsonValue10.toJsonValue();
            if (jsonValue11 != null) {
                throw new NullPointerException(str);
            }
            boolValueOf6 = jsonValue11;
        }
        boolean zBooleanValue7 = boolValueOf6.booleanValue();
        JsonMap jsonMapRequireMap13 = jsonValue.requireMap();
        Intrinsics.checkNotNullExpressionValue(jsonMapRequireMap13, "requireMap(...)");
        jsonValue12 = jsonMapRequireMap13.get("notificationPermissionStatus");
        if (jsonValue12 == null) {
            jsonValue13 = null;
        } else {
            orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(String.class);
            if (!Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class))) {
                jsonValue13 = jsonValue12.optString();
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                jsonValue13 = (String) Boolean.valueOf(jsonValue12.getBoolean(false));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                jsonValue13 = (String) Long.valueOf(jsonValue12.getLong(0L));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(ULong.class))) {
                jsonValue13 = (String) ULong.box-impl(ULong.constructor-impl(jsonValue12.getLong(0L)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                jsonValue13 = (String) Double.valueOf(jsonValue12.getDouble(0.0d));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                jsonValue13 = (String) Float.valueOf(jsonValue12.getFloat(0.0f));
            } else if (!Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(Integer.class))) {
                jsonValue13 = (String) Integer.valueOf(jsonValue12.getInt(0));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(UInt.class))) {
                jsonValue13 = (String) UInt.box-impl(UInt.constructor-impl(jsonValue12.getInt(0)));
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonList.class))) {
                jsonValue13 = (String) jsonValue12.optList();
            } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonMap.class))) {
                jsonValue13 = (String) jsonValue12.optMap();
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JsonValue.class))) {
                    throw new JsonException("Invalid type '" + String.class.getSimpleName() + "' for field 'notificationPermissionStatus" + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                jsonValue13 = jsonValue12.toJsonValue();
            }
        }
        this(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue7, jsonValue13);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NotificationStatus(@NotNull PushNotificationStatus pushNotificationStatus, @Nullable String str) {
        this(pushNotificationStatus.isUserNotificationsEnabled(), pushNotificationStatus.getAreNotificationsAllowed(), pushNotificationStatus.isPushPrivacyFeatureEnabled(), pushNotificationStatus.isPushTokenRegistered(), pushNotificationStatus.isUserOptedIn(), pushNotificationStatus.isOptIn(), str);
        Intrinsics.checkNotNullParameter(pushNotificationStatus, "status");
    }

    @NotNull
    public JsonValue toJsonValue() {
        JsonValue jsonValue = JsonExtensionsKt.jsonMapOf(new Pair[]{TuplesKt.to("isUserNotificationsEnabled", Boolean.valueOf(this.isUserNotificationsEnabled)), TuplesKt.to("areNotificationsAllowed", Boolean.valueOf(this.areNotificationsAllowed)), TuplesKt.to("isPushPrivacyFeatureEnabled", Boolean.valueOf(this.isPushPrivacyFeatureEnabled)), TuplesKt.to("isPushTokenRegistered", Boolean.valueOf(this.isPushTokenRegistered)), TuplesKt.to("isUserOptedIn", Boolean.valueOf(this.isUserOptedIn)), TuplesKt.to("isOptedIn", Boolean.valueOf(this.isOptedIn)), TuplesKt.to("notificationPermissionStatus", this.notificationPermissionStatus)}).toJsonValue();
        Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
        return jsonValue;
    }
}
