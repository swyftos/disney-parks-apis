package io.branch.referral;

import com.tekartik.sqflite.Constant;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ServerResponse {
    private String message_;
    private Object post_;
    private String requestId_;
    private int statusCode_;
    private String tag_;

    public ServerResponse(String str, int i, String str2, String str3) {
        this.tag_ = str;
        this.statusCode_ = i;
        this.requestId_ = str2;
        this.message_ = str3;
    }

    public String getTag() {
        return this.tag_;
    }

    public int getStatusCode() {
        return this.statusCode_;
    }

    public void setPost(Object obj) {
        this.post_ = obj;
    }

    public JSONObject getObject() {
        Object obj = this.post_;
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        return new JSONObject();
    }

    public JSONArray getArray() {
        Object obj = this.post_;
        if (obj instanceof JSONArray) {
            return (JSONArray) obj;
        }
        return null;
    }

    public String getFailReason() {
        String string = "";
        try {
            JSONObject object = getObject();
            return (object == null || !object.has(Constant.PARAM_ERROR) || !object.getJSONObject(Constant.PARAM_ERROR).has(Constant.PARAM_ERROR_MESSAGE) || (string = object.getJSONObject(Constant.PARAM_ERROR).getString(Constant.PARAM_ERROR_MESSAGE)) == null || string.trim().length() <= 0) ? string : string + ".";
        } catch (Exception e) {
            BranchLogger.w("Caught Exception ServerResponse getFailReason: " + e.getMessage());
            return string;
        }
    }

    public String getMessage() {
        return this.message_;
    }
}
