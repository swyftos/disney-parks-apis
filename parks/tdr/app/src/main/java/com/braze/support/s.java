package com.braze.support;

import com.braze.enums.inappmessage.MessageType;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.models.inappmessage.InAppMessageControl;
import com.braze.models.inappmessage.InAppMessageFull;
import com.braze.models.inappmessage.InAppMessageHtml;
import com.braze.models.inappmessage.InAppMessageHtmlFull;
import com.braze.models.inappmessage.InAppMessageModal;
import com.braze.models.inappmessage.InAppMessageSlideup;
import com.braze.support.s;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15378a = BrazeLogger.INSTANCE.getBrazeLogTag("InAppMessageModelUtils");

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final InAppMessageBase a(final JSONObject jSONObject, com.braze.managers.r rVar) throws NoWhenBranchMatchedException {
        MessageType messageType;
        InAppMessageBase inAppMessageFull;
        t.f(jSONObject, "inAppMessageJson");
        t.f(rVar, "brazeManager");
        try {
            t.f(jSONObject, "inAppMessageJson");
            int i5 = 0;
            if (jSONObject.optBoolean("is_control", false)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15378a, BrazeLogger.Priority.D, (Throwable) null, false, new Ka.a() { // from class: c3.m1
                    public final Object invoke() {
                        return s.a();
                    }
                }, 12, (Object) null);
                return new InAppMessageControl(jSONObject, rVar);
            }
            try {
                String string = jSONObject.getString("type");
                t.e(string, "getString(...)");
                Locale locale = Locale.US;
                t.e(locale, "US");
                String upperCase = string.toUpperCase(locale);
                t.e(upperCase, "toUpperCase(...)");
                MessageType[] messageTypeArrValues = MessageType.values();
                int length = messageTypeArrValues.length;
                while (true) {
                    if (i5 >= length) {
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                    }
                    messageType = messageTypeArrValues[i5];
                    if (t.a(messageType.name(), upperCase)) {
                        break;
                    }
                    i5++;
                }
            } catch (Exception unused) {
                messageType = null;
            }
            if (messageType == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15378a, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: c3.n1
                    public final Object invoke() {
                        return s.a(jSONObject);
                    }
                }, 12, (Object) null);
                return null;
            }
            int i6 = r.f15377a[messageType.ordinal()];
            if (i6 == 1) {
                inAppMessageFull = new InAppMessageFull(jSONObject, rVar);
            } else if (i6 == 2) {
                inAppMessageFull = new InAppMessageModal(jSONObject, rVar);
            } else if (i6 == 3) {
                inAppMessageFull = new InAppMessageSlideup(jSONObject, rVar);
            } else if (i6 == 4) {
                inAppMessageFull = new InAppMessageHtmlFull(jSONObject, rVar);
            } else {
                if (i6 != 5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15378a, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.o1
                        public final Object invoke() {
                            return s.b(jSONObject);
                        }
                    }, 12, (Object) null);
                    return null;
                }
                inAppMessageFull = new InAppMessageHtml(jSONObject, rVar);
            }
            return inAppMessageFull;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15378a, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: c3.p1
                public final Object invoke() {
                    return s.c(jSONObject);
                }
            }, 8, (Object) null);
            return null;
        }
    }

    public static final String b(JSONObject jSONObject) {
        return "Unknown in-app message type. Returning null: " + JsonUtils.getPrettyPrintedString(jSONObject);
    }

    public static final String c(JSONObject jSONObject) {
        return "Failed to deserialize the in-app message: " + JsonUtils.getPrettyPrintedString(jSONObject) + ". Returning null.";
    }

    public static final String a() {
        return "Deserializing control in-app message.";
    }

    public static final String a(JSONObject jSONObject) {
        return "In-app message type was unknown for in-app message: " + JsonUtils.getPrettyPrintedString(jSONObject);
    }
}
