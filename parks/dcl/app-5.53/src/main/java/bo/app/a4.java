package bo.app;

import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import com.braze.enums.BrazeDateFormat;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import java.util.Date;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class a4 implements c2 {
    private static final String f = BrazeLogger.getBrazeLogTag(a4.class);
    private final b4 b;
    private final String c;
    private final int d;
    private Object e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b4.values().length];
            a = iArr;
            try {
                iArr[b4.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b4.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b4.DATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b4.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    a4(b4 b4Var, String str, int i) {
        this.b = b4Var;
        this.c = str;
        this.d = i;
    }

    private boolean b(Object obj) {
        if (!(obj instanceof Integer) && !(obj instanceof Double)) {
            return this.d == 2;
        }
        double dDoubleValue = ((Number) obj).doubleValue();
        double dDoubleValue2 = ((Number) this.e).doubleValue();
        int i = this.d;
        if (i == 1) {
            return dDoubleValue == dDoubleValue2;
        }
        if (i == 2) {
            return dDoubleValue != dDoubleValue2;
        }
        if (i != 3) {
            return i == 5 && dDoubleValue < dDoubleValue2;
        }
        return dDoubleValue > dDoubleValue2;
    }

    private boolean c(Object obj) {
        if (!(obj instanceof String)) {
            int i = this.d;
            return i == 2 || i == 17;
        }
        int i2 = this.d;
        if (i2 == 1) {
            return obj.equals(this.e);
        }
        if (i2 == 2) {
            return !obj.equals(this.e);
        }
        if (i2 == 10) {
            return a((String) this.e, (String) obj);
        }
        if (i2 != 17) {
            return false;
        }
        return !a((String) this.e, (String) obj);
    }

    @Override // bo.app.c2
    public boolean a(u2 u2Var) {
        Object objOpt;
        if (!(u2Var instanceof w2)) {
            return false;
        }
        BrazeProperties brazePropertiesC = ((w2) u2Var).c();
        if (brazePropertiesC != null) {
            try {
                objOpt = brazePropertiesC.forJsonPut().opt(this.c);
            } catch (Exception e) {
                BrazeLogger.e(f, "Caught exception checking property filter condition.", e);
                return false;
            }
        } else {
            objOpt = null;
        }
        if (objOpt == null) {
            int i = this.d;
            return i == 12 || i == 17 || i == 2;
        }
        int i2 = this.d;
        if (i2 == 11) {
            return true;
        }
        if (i2 == 12) {
            return false;
        }
        int i3 = a.a[this.b.ordinal()];
        if (i3 == 1) {
            return c(objOpt);
        }
        if (i3 == 2) {
            return a(objOpt);
        }
        if (i3 == 3) {
            return a(objOpt, u2Var.b());
        }
        if (i3 != 4) {
            return false;
        }
        return b(objOpt);
    }

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JSONObject forJsonPut() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.b.equals(b4.UNKNOWN)) {
                jSONObject.put("property_type", this.b.toString());
            }
            jSONObject.put("property_key", this.c);
            jSONObject.put("comparator", this.d);
            jSONObject.put("property_value", this.e);
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.e(f, "Caught exception creating property filter Json.", e);
            return jSONObject;
        }
    }

    protected a4(JSONObject jSONObject) {
        this((b4) JsonUtils.optEnum(jSONObject, "property_type", b4.class, b4.UNKNOWN), jSONObject.getString("property_key"), jSONObject.getInt("comparator"));
        if (jSONObject.has("property_value")) {
            if (this.b.equals(b4.STRING)) {
                this.e = jSONObject.getString("property_value");
                return;
            }
            if (this.b.equals(b4.BOOLEAN)) {
                this.e = Boolean.valueOf(jSONObject.getBoolean("property_value"));
            } else if (this.b.equals(b4.NUMBER)) {
                this.e = Double.valueOf(jSONObject.getDouble("property_value"));
            } else if (this.b.equals(b4.DATE)) {
                this.e = Long.valueOf(jSONObject.getLong("property_value"));
            }
        }
    }

    private boolean a(Object obj, long j) {
        Date date = null;
        if (obj instanceof String) {
            try {
                date = DateTimeUtils.parseDate((String) obj, BrazeDateFormat.LONG);
            } catch (Exception e) {
                BrazeLogger.e(f, "Caught exception trying to parse date in compareTimestamps", e);
            }
        }
        if (date == null) {
            return this.d == 2;
        }
        long timeFromEpochInSeconds = DateTimeUtils.getTimeFromEpochInSeconds(date);
        long jLongValue = ((Number) this.e).longValue();
        int i = this.d;
        if (i == 15) {
            return timeFromEpochInSeconds < j + jLongValue;
        }
        if (i == 16) {
            return timeFromEpochInSeconds > j + jLongValue;
        }
        switch (i) {
            case 1:
                return timeFromEpochInSeconds == jLongValue;
            case 2:
                return timeFromEpochInSeconds != jLongValue;
            case 3:
                return timeFromEpochInSeconds > jLongValue;
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return timeFromEpochInSeconds >= j - jLongValue;
            case 5:
                return timeFromEpochInSeconds < jLongValue;
            case 6:
                return timeFromEpochInSeconds <= j - jLongValue;
            default:
                return false;
        }
    }

    private boolean a(Object obj) {
        if (!(obj instanceof Boolean)) {
            return this.d == 2;
        }
        int i = this.d;
        if (i == 1) {
            return obj.equals(this.e);
        }
        if (i != 2) {
            return false;
        }
        return !obj.equals(this.e);
    }

    static boolean a(String str, String str2) {
        return Pattern.compile(str, 2).matcher(str2).find();
    }
}
