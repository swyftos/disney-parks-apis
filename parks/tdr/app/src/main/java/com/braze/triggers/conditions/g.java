package com.braze.triggers.conditions;

import com.braze.enums.BrazeDateFormat;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import java.util.Date;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f15409e = BrazeLogger.getBrazeLogTag((Class<?>) g.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.enums.a f15410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f15413d;

    public g(JSONObject jSONObject) throws JSONException {
        com.braze.triggers.enums.a aVar = (com.braze.triggers.enums.a) JsonUtils.optEnum(jSONObject, "property_type", com.braze.triggers.enums.a.class, com.braze.triggers.enums.a.UNKNOWN);
        String string = jSONObject.getString("property_key");
        int i5 = jSONObject.getInt("comparator");
        this.f15410a = aVar;
        this.f15411b = string;
        this.f15412c = i5;
        if (jSONObject.has("property_value")) {
            if (aVar.equals(com.braze.triggers.enums.a.STRING)) {
                this.f15413d = jSONObject.getString("property_value");
                return;
            }
            if (aVar.equals(com.braze.triggers.enums.a.BOOLEAN)) {
                this.f15413d = Boolean.valueOf(jSONObject.getBoolean("property_value"));
            } else if (aVar.equals(com.braze.triggers.enums.a.NUMBER)) {
                this.f15413d = Double.valueOf(jSONObject.getDouble("property_value"));
            } else if (aVar.equals(com.braze.triggers.enums.a.DATE)) {
                this.f15413d = Long.valueOf(jSONObject.getLong("property_value"));
            }
        }
    }

    @Override // com.braze.triggers.conditions.c
    public final boolean a(com.braze.triggers.events.b bVar) {
        Object objOpt;
        if (!(bVar instanceof com.braze.triggers.events.c)) {
            return false;
        }
        BrazeProperties brazeProperties = ((com.braze.triggers.events.j) ((com.braze.triggers.events.c) bVar)).f15450e;
        Date date = null;
        if (brazeProperties != null) {
            try {
                objOpt = brazeProperties.getKey().opt(this.f15411b);
            } catch (Exception e5) {
                BrazeLogger.e(f15409e, "Caught exception checking property filter condition.", e5);
                return false;
            }
        } else {
            objOpt = null;
        }
        if (objOpt == null) {
            int i5 = this.f15412c;
            return i5 == 12 || i5 == 17 || i5 == 2;
        }
        int i6 = this.f15412c;
        if (i6 == 11) {
            return true;
        }
        if (i6 == 12) {
            return false;
        }
        int iOrdinal = this.f15410a.ordinal();
        if (iOrdinal == 0) {
            return a(objOpt);
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return false;
                }
                if (objOpt instanceof Boolean) {
                    int i7 = this.f15412c;
                    if (i7 == 1) {
                        return objOpt.equals(this.f15413d);
                    }
                    if (i7 == 2) {
                        return !objOpt.equals(this.f15413d);
                    }
                } else if (this.f15412c == 2) {
                    return true;
                }
                return false;
            }
            if (!(objOpt instanceof Integer) && !(objOpt instanceof Double)) {
                if (this.f15412c == 2) {
                }
            }
            double dDoubleValue = ((Number) objOpt).doubleValue();
            double dDoubleValue2 = ((Number) this.f15413d).doubleValue();
            int i8 = this.f15412c;
            if (i8 == 1) {
                return dDoubleValue == dDoubleValue2;
            }
            if (i8 == 2) {
                if (dDoubleValue != dDoubleValue2) {
                }
            }
            if (i8 == 3) {
                if (dDoubleValue > dDoubleValue2) {
                }
            }
            if (i8 == 5 && dDoubleValue < dDoubleValue2) {
            }
        }
        long j5 = ((com.braze.triggers.events.i) bVar).f15447a;
        if (objOpt instanceof String) {
            try {
                date = DateTimeUtils.parseDate((String) objOpt, BrazeDateFormat.LONG);
            } catch (Exception e6) {
                BrazeLogger.e(f15409e, "Caught exception trying to parse date in compareTimestamps", e6);
            }
        }
        if (date != null) {
            long timeFromEpochInSeconds = DateTimeUtils.getTimeFromEpochInSeconds(date);
            long jLongValue = ((Number) this.f15413d).longValue();
            int i9 = this.f15412c;
            if (i9 != 15) {
                if (i9 != 16) {
                    switch (i9) {
                        case 1:
                            if (timeFromEpochInSeconds != jLongValue) {
                                return false;
                            }
                            break;
                            break;
                        case 2:
                            if (timeFromEpochInSeconds == jLongValue) {
                                return false;
                            }
                            break;
                            break;
                        case 3:
                            if (timeFromEpochInSeconds <= jLongValue) {
                                return false;
                            }
                            break;
                            break;
                        case 4:
                            if (timeFromEpochInSeconds < j5 - jLongValue) {
                                return false;
                            }
                            break;
                            break;
                        case 5:
                            if (timeFromEpochInSeconds >= jLongValue) {
                                return false;
                            }
                            break;
                            break;
                        case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                            if (timeFromEpochInSeconds > j5 - jLongValue) {
                                return false;
                            }
                            break;
                            break;
                        default:
                            return false;
                    }
                } else if (timeFromEpochInSeconds <= j5 + jLongValue) {
                    return false;
                }
            } else if (timeFromEpochInSeconds >= j5 + jLongValue) {
                return false;
            }
        } else if (this.f15412c != 2) {
            return false;
        }
        return true;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final Object getKey() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.f15410a.equals(com.braze.triggers.enums.a.UNKNOWN)) {
                jSONObject.put("property_type", this.f15410a.toString());
            }
            jSONObject.put("property_key", this.f15411b);
            jSONObject.put("comparator", this.f15412c);
            jSONObject.put("property_value", this.f15413d);
            return jSONObject;
        } catch (JSONException e5) {
            BrazeLogger.e(f15409e, "Caught exception creating property filter Json.", e5);
            return jSONObject;
        }
    }

    public final boolean a(Object obj) {
        if (!(obj instanceof String)) {
            int i5 = this.f15412c;
            return i5 == 2 || i5 == 17;
        }
        int i6 = this.f15412c;
        if (i6 == 1) {
            return obj.equals(this.f15413d);
        }
        if (i6 == 2) {
            return !obj.equals(this.f15413d);
        }
        if (i6 == 10) {
            return Pattern.compile((String) this.f15413d, 2).matcher((String) obj).find();
        }
        if (i6 != 17) {
            return false;
        }
        return !Pattern.compile((String) this.f15413d, 2).matcher((String) obj).find();
    }
}
