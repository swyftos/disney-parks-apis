package com.venuenext.vncoredata.data.http;

import com.android.volley.k;
import com.android.volley.p;
import com.android.volley.toolbox.f;
import com.android.volley.u;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Http {

    public static class JsonRequest extends OAuthJsonRequest<ObjectQueryResponse> {
        public Object m_Param;

        public JsonRequest(String str, p.b<ObjectQueryResponse> bVar) {
            this(str, (String) null, (OAuth) null, bVar);
        }

        protected ObjectQueryResponse createObjectFromError(u uVar) {
            ObjectQueryResponse objectQueryResponseCreateObjectFromNetworkResponse = createObjectFromNetworkResponse(uVar != null ? uVar.a : null);
            objectQueryResponseCreateObjectFromNetworkResponse.m_Error = uVar;
            return objectQueryResponseCreateObjectFromNetworkResponse;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0098  */
        protected ObjectQueryResponse createObjectFromNetworkResponse(k kVar) {
            Map map;
            String str;
            ObjectQueryResponse objectQueryResponse = new ObjectQueryResponse();
            objectQueryResponse.m_Request = this;
            objectQueryResponse.m_ResponseCode = kVar != null ? kVar.a : -1;
            boolean z = false;
            if (kVar != null && !kVar.e) {
                z = true;
            }
            objectQueryResponse.m_IsModified = z;
            try {
                objectQueryResponse.m_String = OAuthJsonRequest.parseResponseString(kVar);
            } catch (Exception unused) {
            }
            if (objectQueryResponse.m_String != null && (objectQueryResponse.m_ResponseCode == 200 || objectQueryResponse.m_ResponseCode == 201 || objectQueryResponse.m_ResponseCode == 202 || objectQueryResponse.m_ResponseCode == 304)) {
                objectQueryResponse.m_String = objectQueryResponse.m_String.trim();
                try {
                    if (objectQueryResponse.m_String.startsWith(Constants.URL_TOKEN_CHARACTER_START)) {
                        objectQueryResponse.m_Object = new JSONObject(objectQueryResponse.m_String);
                    } else if (objectQueryResponse.m_String.startsWith("[")) {
                        objectQueryResponse.m_List = new JSONArray(objectQueryResponse.m_String);
                    } else if (kVar != null && (map = kVar.c) != null) {
                        objectQueryResponse.responseHeaders = map;
                        str = (String) map.get("ETag");
                        if (str != null) {
                            objectQueryResponse.m_ETag = str;
                        }
                    }
                } catch (Exception unused2) {
                }
                if (kVar != null) {
                    objectQueryResponse.responseHeaders = map;
                    str = (String) map.get("ETag");
                    if (str != null) {
                        objectQueryResponse.m_ETag = str;
                    }
                }
            }
            return objectQueryResponse;
        }

        public void deliverError(u uVar) {
            deliverResponse(createObjectFromError(uVar));
        }

        public Object getParam() {
            return this.m_Param;
        }

        protected p<ObjectQueryResponse> parseNetworkResponse(k kVar) {
            return p.c(createObjectFromNetworkResponse(kVar), f.c(kVar));
        }

        public void setParam(Object obj) {
            this.m_Param = obj;
        }

        public JsonRequest(String str, OAuth oAuth, p.b<ObjectQueryResponse> bVar) {
            this(str, (String) null, oAuth, bVar);
        }

        public JsonRequest(String str, String str2, OAuth oAuth, p.b<ObjectQueryResponse> bVar) {
            super(str2 != null ? 1 : 0, str, str2, oAuth, bVar, null);
        }

        public JsonRequest(String str, int i, OAuth oAuth, p.b<ObjectQueryResponse> bVar) {
            super(i, str, null, oAuth, bVar, null);
        }

        public JsonRequest(int i, String str, String str2, OAuth oAuth, p.b<ObjectQueryResponse> bVar) {
            super(i, str, str2, oAuth, bVar, null);
        }
    }

    public static class ObjectQueryResponse {
        private String m_ETag;
        private Exception m_Error;
        private boolean m_IsModified;
        private JSONArray m_List;
        private JSONObject m_Object;
        private JsonRequest m_Request;
        private int m_ResponseCode;
        private String m_String;
        private Map<String, String> responseHeaders;

        public String getETag() {
            return this.m_ETag;
        }

        public Exception getError() {
            return this.m_Error;
        }

        public JSONArray getList() {
            return this.m_List;
        }

        public JSONObject getObject() {
            return this.m_Object;
        }

        public JsonRequest getRequest() {
            return this.m_Request;
        }

        public int getResponseCode() {
            return this.m_ResponseCode;
        }

        public String getResponseHeaderValue(String str) {
            Map<String, String> map;
            if (Utils.Str.isEmpty(str) || (map = this.responseHeaders) == null) {
                return null;
            }
            return map.get(str);
        }

        public String getString() {
            return this.m_String;
        }

        public boolean isModified() {
            return this.m_IsModified;
        }

        public void setResponseCode(int i) {
            this.m_ResponseCode = i;
        }
    }

    public static class StatusRequest extends OAuthJsonRequest<Integer> {
        public StatusRequest(String str, String str2, OAuth oAuth, p.b<Integer> bVar) {
            super(1, str, str2, oAuth, bVar, null);
        }

        public void deliverError(u uVar) {
            k kVar = uVar.a;
            deliverResponse(Integer.valueOf(kVar != null ? kVar.a : 1000));
        }

        protected p<Integer> parseNetworkResponse(k kVar) {
            return p.c(Integer.valueOf(kVar.a), f.c(kVar));
        }

        public StatusRequest(int i, String str, String str2, OAuth oAuth, p.b<Integer> bVar) {
            super(i, str, str2, oAuth, bVar, null);
        }
    }

    public static class StringQueryResponse {
        private Exception m_Error;
        private StringRequest m_Request;
        private int m_ResponseCode;
        private String m_String;

        StringQueryResponse() {
        }

        public Exception getError() {
            return this.m_Error;
        }

        public StringRequest getRequest() {
            return this.m_Request;
        }

        public int getResponseCode() {
            return this.m_ResponseCode;
        }

        public String getString() {
            return this.m_String;
        }

        StringQueryResponse(StringRequest stringRequest, k kVar) {
            String str;
            this.m_Request = stringRequest;
            this.m_ResponseCode = kVar != null ? kVar.a : -1;
            if (kVar != null) {
                try {
                    str = new String(kVar.b, f.d(kVar.c));
                } catch (Exception unused) {
                    return;
                }
            } else {
                str = null;
            }
            this.m_String = str;
        }

        StringQueryResponse(StringRequest stringRequest, u uVar) {
            this(stringRequest, uVar != null ? uVar.a : null);
            this.m_Error = uVar;
        }
    }

    public static class StringRequest extends OAuthJsonRequest<StringQueryResponse> {
        public StringRequest(String str, OAuth oAuth, p.b<StringQueryResponse> bVar) {
            this(str, null, oAuth, bVar);
        }

        public void deliverError(u uVar) {
            deliverResponse(new StringQueryResponse(this, uVar));
        }

        protected p<StringQueryResponse> parseNetworkResponse(k kVar) {
            return p.c(new StringQueryResponse(this, kVar), f.c(kVar));
        }

        public StringRequest(String str, String str2, OAuth oAuth, p.b<StringQueryResponse> bVar) {
            super(str2 != null ? 1 : 0, str, str2, oAuth, bVar, null);
        }
    }
}
