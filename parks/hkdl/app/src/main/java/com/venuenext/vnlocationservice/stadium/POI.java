package com.venuenext.vnlocationservice.stadium;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import com.android.volley.k;
import com.android.volley.m;
import com.android.volley.p;
import com.android.volley.toolbox.f;
import com.android.volley.u;
import com.venuenext.vncoredata.data.User;
import com.venuenext.vncoredata.data.http.OAuthJsonRequest;
import com.venuenext.vncoredata.utils.Utils;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class POI {
    protected boolean m_ActiveStand;
    protected String m_AisleUuid;
    protected String m_Category;
    protected int m_ExpressCrowdedness;
    protected boolean m_HasActiveStand;
    protected String m_Identifier;
    protected String m_Name;
    protected PointF m_Point;
    protected String m_Section;
    protected String m_StandUuid;
    protected int m_WalkupCrowdedness;

    public static class List extends ArrayList<POI> {
        private static final long serialVersionUID = 1;

        public List() {
        }

        protected static List fromJSON(JSONArray jSONArray) {
            if (jSONArray != null) {
                return new List(jSONArray);
            }
            return null;
        }

        protected POI getAislePOI(String str) {
            if (str == null) {
                return null;
            }
            for (POI poi : this) {
                if (poi.getAisleUuid() != null && poi.getAisleUuid().compareToIgnoreCase(str) == 0) {
                    return poi;
                }
            }
            return null;
        }

        protected POI getStandPOI(String str) {
            if (str == null) {
                return null;
            }
            for (POI poi : this) {
                if (poi.getStandUuid() != null && poi.getStandUuid().compareToIgnoreCase(str) == 0) {
                    return poi;
                }
            }
            return null;
        }

        protected void load(JSONArray jSONArray) {
            clear();
            int length = jSONArray != null ? jSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                POI poiFromJSON = jSONObjectOptJSONObject != null ? POI.fromJSON(jSONObjectOptJSONObject) : null;
                if (poiFromJSON != null) {
                    add(poiFromJSON);
                }
            }
        }

        protected List(JSONArray jSONArray) {
            load(jSONArray);
        }

        public static List fromJSON(JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("hits") : null;
            if (jSONObjectOptJSONObject != null) {
                return fromJSON(jSONObjectOptJSONObject.optJSONArray("hits"));
            }
            return null;
        }
    }

    public static class Request extends OAuthJsonRequest<List> {
        public Request(p.b<List> bVar, String str) {
            super(str, (String) null, User.getInstance().getUserAuthProvider(), bVar, (p.a) null);
        }

        public void deliverError(u uVar) {
            deliverResponse((Object) null);
        }

        protected p<List> parseNetworkResponse(k kVar) {
            try {
                return p.c(List.fromJSON(OAuthJsonRequest.parseResponseJsonObject(kVar)), f.c(kVar));
            } catch (UnsupportedEncodingException e) {
                return p.a(new m(e));
            } catch (JSONException e2) {
                return p.a(new m(e2));
            }
        }
    }

    public POI() {
    }

    protected static POI fromJSON(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new POI(jSONObject);
        }
        return null;
    }

    public boolean getActiveStand() {
        return this.m_ActiveStand;
    }

    public String getAisleUuid() {
        return this.m_AisleUuid;
    }

    public String getCategory() {
        return this.m_Category;
    }

    public int getExpressCrowdedness() {
        return this.m_ExpressCrowdedness;
    }

    public boolean getHasActiveStand() {
        return this.m_HasActiveStand;
    }

    public String getIdentifier() {
        return this.m_Identifier;
    }

    public String getMapId() {
        String str = this.m_Identifier;
        String[] strArrSplit = str != null ? str.split("_") : null;
        if (strArrSplit != null) {
            return strArrSplit[0];
        }
        return null;
    }

    public String getName() {
        return this.m_Name;
    }

    public PointF getPoint() {
        return this.m_Point;
    }

    public String getSection() {
        return this.m_Section;
    }

    public String getStandUuid() {
        return this.m_StandUuid;
    }

    public int getWalkupCrowdedness() {
        return this.m_WalkupCrowdedness;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x014c  */
    protected void load(JSONObject jSONObject) {
        String strOptString;
        this.m_Identifier = Utils.JSON.optString(jSONObject, "_id", null);
        this.m_Point = new PointF();
        if (jSONObject.has("_source")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("_source");
            this.m_StandUuid = Utils.JSON.optString(jSONObjectOptJSONObject, "stand_uuid", null);
            this.m_AisleUuid = Utils.JSON.optString(jSONObjectOptJSONObject, "aisle_uuid", null);
            this.m_Name = Utils.JSON.optString(jSONObjectOptJSONObject, "name", null);
            this.m_Point.x = (float) jSONObjectOptJSONObject.optDouble("x");
            this.m_Point.y = (float) jSONObjectOptJSONObject.optDouble("y");
            this.m_WalkupCrowdedness = Crowdedness.fromString(Utils.JSON.optString(jSONObjectOptJSONObject, "crowdedness", null));
            this.m_ExpressCrowdedness = Crowdedness.fromString(Utils.JSON.optString(jSONObjectOptJSONObject, "express_crowdedness", null));
            if (jSONObjectOptJSONObject.has("active")) {
                this.m_ActiveStand = Utils.JSON.optBoolean(jSONObjectOptJSONObject, "active", false);
                this.m_HasActiveStand = true;
            } else {
                this.m_HasActiveStand = false;
            }
            strOptString = Utils.JSON.optString(jSONObjectOptJSONObject, "description", null);
        } else if (jSONObject.has("fields")) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fields");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("stand_uuid");
            this.m_StandUuid = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? null : jSONArrayOptJSONArray.optString(0);
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("aisle_uuid");
            this.m_AisleUuid = (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) ? null : jSONArrayOptJSONArray2.optString(0);
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("x");
            float fOptDouble = 0.0f;
            this.m_Point.x = (jSONArrayOptJSONArray3 == null || jSONArrayOptJSONArray3.length() <= 0) ? 0.0f : (float) jSONArrayOptJSONArray3.optDouble(0);
            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject2.optJSONArray("y");
            PointF pointF = this.m_Point;
            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                fOptDouble = (float) jSONArrayOptJSONArray4.optDouble(0);
            }
            pointF.y = fOptDouble;
            JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject2.optJSONArray("name");
            this.m_Name = (jSONArrayOptJSONArray5 == null || jSONArrayOptJSONArray5.length() <= 0) ? null : jSONArrayOptJSONArray5.optString(0);
            JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject2.optJSONArray("crowdedness");
            this.m_WalkupCrowdedness = Crowdedness.fromString((jSONArrayOptJSONArray6 == null || jSONArrayOptJSONArray6.length() <= 0) ? null : jSONArrayOptJSONArray6.optString(0));
            JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject2.optJSONArray("express_crowdedness");
            this.m_ExpressCrowdedness = Crowdedness.fromString((jSONArrayOptJSONArray7 == null || jSONArrayOptJSONArray7.length() <= 0) ? null : jSONArrayOptJSONArray7.optString(0));
            JSONArray jSONArrayOptJSONArray8 = jSONObjectOptJSONObject2.optJSONArray("active");
            if (jSONArrayOptJSONArray8 == null || jSONArrayOptJSONArray8.length() <= 0) {
                this.m_HasActiveStand = false;
            } else {
                this.m_ActiveStand = jSONArrayOptJSONArray8.optBoolean(0);
                this.m_HasActiveStand = true;
            }
            JSONArray jSONArrayOptJSONArray9 = jSONObjectOptJSONObject2.optJSONArray("description");
            if (jSONArrayOptJSONArray9 == null || jSONArrayOptJSONArray9.length() <= 0) {
                strOptString = null;
            } else {
                strOptString = jSONArrayOptJSONArray9.optString(0);
            }
        } else {
            strOptString = null;
        }
        String[] strArrSplit = strOptString != null ? strOptString.split(":") : null;
        int length = strArrSplit != null ? strArrSplit.length : 0;
        this.m_Category = length > 0 ? strArrSplit[0] : null;
        this.m_Section = 1 < length ? strArrSplit[1] : null;
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("[\nIdentifier:%s\nStandUuid:%s\nAisleUuid:%s\nName:%s\nPoint:%s\nCategory:%s\nSection:%s\nWalkupCrowdedness:%d\nExpressCrowdedness:%d\nHasActiveStand:%b\nActiveStand:%b\n]", this.m_Identifier, this.m_StandUuid, this.m_AisleUuid, this.m_Name, this.m_Point, this.m_Category, this.m_Section, Integer.valueOf(this.m_WalkupCrowdedness), Integer.valueOf(this.m_ExpressCrowdedness), Boolean.valueOf(this.m_HasActiveStand), Boolean.valueOf(this.m_ActiveStand));
    }

    public POI(JSONObject jSONObject) {
        load(jSONObject);
    }
}
