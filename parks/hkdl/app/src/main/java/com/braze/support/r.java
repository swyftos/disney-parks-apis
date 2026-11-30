package com.braze.support;

import com.braze.enums.inappmessage.MessageType;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.models.inappmessage.InAppMessageControl;
import com.braze.models.inappmessage.InAppMessageFull;
import com.braze.models.inappmessage.InAppMessageHtml;
import com.braze.models.inappmessage.InAppMessageHtmlFull;
import com.braze.models.inappmessage.InAppMessageModal;
import com.braze.models.inappmessage.InAppMessageSlideup;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class r {
    public static final String a = BrazeLogger.INSTANCE.getBrazeLogTag("InAppMessageModelUtils");

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final InAppMessageBase a(final JSONObject jSONObject, com.braze.managers.q qVar) throws NoWhenBranchMatchedException {
        MessageType messageType;
        InAppMessageBase inAppMessageFull;
        Intrinsics.checkNotNullParameter(jSONObject, "inAppMessageJson");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        try {
            Intrinsics.checkNotNullParameter(jSONObject, "inAppMessageJson");
            int i = 0;
            if (jSONObject.optBoolean("is_control", false)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, a, BrazeLogger.Priority.D, (Throwable) null, false, new Function0() { // from class: wf.k3
                    public final Object invoke() {
                        return com.braze.support.r.a();
                    }
                }, 12, (Object) null);
                return new InAppMessageControl(jSONObject, qVar);
            }
            try {
                String string = jSONObject.getString("type");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Locale locale = Locale.US;
                Intrinsics.checkNotNullExpressionValue(locale, "US");
                String upperCase = string.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                MessageType[] messageTypeArrValues = MessageType.values();
                int length = messageTypeArrValues.length;
                while (true) {
                    if (i >= length) {
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                    }
                    messageType = messageTypeArrValues[i];
                    if (Intrinsics.areEqual(messageType.name(), upperCase)) {
                        break;
                    }
                    i++;
                }
            } catch (Exception unused) {
                messageType = null;
            }
            if (messageType == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, a, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: wf.l3
                    public final Object invoke() {
                        return com.braze.support.r.a(jSONObject);
                    }
                }, 12, (Object) null);
                return null;
            }
            int i2 = q.a[messageType.ordinal()];
            if (i2 == 1) {
                inAppMessageFull = new InAppMessageFull(jSONObject, qVar);
            } else if (i2 == 2) {
                inAppMessageFull = new InAppMessageModal(jSONObject, qVar);
            } else if (i2 == 3) {
                inAppMessageFull = new InAppMessageSlideup(jSONObject, qVar);
            } else if (i2 == 4) {
                inAppMessageFull = new InAppMessageHtmlFull(jSONObject, qVar);
            } else {
                if (i2 != 5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, a, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: wf.m3
                        public final Object invoke() {
                            return com.braze.support.r.b(jSONObject);
                        }
                    }, 12, (Object) null);
                    return null;
                }
                inAppMessageFull = new InAppMessageHtml(jSONObject, qVar);
            }
            return inAppMessageFull;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, a, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: wf.n3
                public final Object invoke() {
                    return com.braze.support.r.c(jSONObject);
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
