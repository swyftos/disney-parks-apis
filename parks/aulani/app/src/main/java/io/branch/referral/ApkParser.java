package io.branch.referral;

import android.content.Context;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class ApkParser {
    private static final int endDocTag = 1048833;
    private static final int endTag = 1048835;
    private static final int startTag = 1048834;

    ApkParser() {
    }

    public JSONObject decompressXMLForValidator(byte[] bArr, Context context) {
        int i;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        int i2 = 36;
        int iLEW = (LEW(bArr, 16) * 4) + 36;
        int iLEW2 = LEW(bArr, 12);
        int i3 = iLEW2;
        while (true) {
            int length = bArr.length - 4;
            i = startTag;
            if (i3 >= length) {
                break;
            }
            if (LEW(bArr, i3) == startTag) {
                iLEW2 = i3;
                break;
            }
            i3 += 4;
        }
        String str = "";
        while (iLEW2 < bArr.length) {
            try {
                int iLEW3 = LEW(bArr, iLEW2);
                if (iLEW3 != i) {
                    if (iLEW3 != endTag) {
                        break;
                    }
                    iLEW2 += 24;
                } else {
                    int iLEW4 = LEW(bArr, iLEW2 + 28);
                    iLEW2 += 36;
                    int i4 = 0;
                    while (i4 < iLEW4) {
                        int iLEW5 = LEW(bArr, iLEW2 + 4);
                        int iLEW6 = LEW(bArr, iLEW2 + 8);
                        int iLEW7 = LEW(bArr, iLEW2 + 16);
                        int i5 = iLEW2 + 20;
                        String strCompXmlString = compXmlString(bArr, i2, iLEW, iLEW5);
                        int i6 = iLEW4;
                        if ("scheme".equals(strCompXmlString)) {
                            String strCompXmlString2 = iLEW6 != -1 ? compXmlString(bArr, 36, iLEW, iLEW6) : BranchUtil.decodeResourceId(context, iLEW7);
                            if (validURI(strCompXmlString2)) {
                                if (!jSONObject.has(strCompXmlString2)) {
                                    jSONObject.put(strCompXmlString2, new JSONArray());
                                } else if (jSONObject.has(SessionDescription.SUPPORTED_SDP_VERSION)) {
                                    jSONObject.put(strCompXmlString2, (JSONArray) jSONObject.get(SessionDescription.SUPPORTED_SDP_VERSION));
                                    jSONObject.remove(SessionDescription.SUPPORTED_SDP_VERSION);
                                }
                                str = strCompXmlString2;
                            }
                            if ("http".equals(strCompXmlString2) || "https".equals(strCompXmlString2)) {
                                str = strCompXmlString2;
                            }
                        } else if ("host".equals(strCompXmlString)) {
                            String strCompXmlString3 = iLEW6 != -1 ? compXmlString(bArr, 36, iLEW, iLEW6) : BranchUtil.decodeResourceId(context, iLEW7);
                            if (jSONObject.has(str) && str != null && !"https".equals(str) && !"http".equals(str)) {
                                JSONArray jSONArray2 = jSONObject.getJSONArray(str);
                                jSONArray2.put(strCompXmlString3);
                                jSONObject.put(str, jSONArray2);
                            } else if ("https".equals(str) || "http".equals(str)) {
                                jSONArray.put(strCompXmlString3);
                            } else {
                                JSONArray jSONArray3 = new JSONArray();
                                jSONArray3.put(strCompXmlString3);
                                jSONObject.put(SessionDescription.SUPPORTED_SDP_VERSION, jSONArray3);
                            }
                        } else {
                            if (AppMeasurementSdk.ConditionalUserProperty.NAME.equals(strCompXmlString)) {
                                i2 = 36;
                                if ("android.intent.action.VIEW".equals(iLEW6 != -1 ? compXmlString(bArr, 36, iLEW, iLEW6) : BranchUtil.decodeResourceId(context, iLEW7))) {
                                    str = null;
                                }
                            }
                            i4++;
                            iLEW2 = i5;
                            iLEW4 = i6;
                        }
                        i2 = 36;
                        i4++;
                        iLEW2 = i5;
                        iLEW4 = i6;
                    }
                }
                i = startTag;
            } catch (JSONException e) {
                BranchLogger.w("Caught JSONException " + e.getMessage());
                return jSONObject2;
            }
        }
        jSONObject.remove(SessionDescription.SUPPORTED_SDP_VERSION);
        jSONObject2.put(Defines.Jsonkey.URIScheme.getKey(), jSONObject);
        jSONObject2.put(Defines.Jsonkey.AppLinks.getKey(), jSONArray);
        return jSONObject2;
    }

    private boolean validURI(String str) {
        return (str == null || "http".equals(str) || str.equals("https") || str.equals("geo") || str.equals("*") || str.equals("package") || str.equals("sms") || str.equals("smsto") || str.equals("mms") || str.equals("mmsto") || str.equals("tel") || str.equals("voicemail") || str.equals("file") || str.equals("content") || str.equals("mailto")) ? false : true;
    }

    private String compXmlString(byte[] bArr, int i, int i2, int i3) {
        if (i3 < 0) {
            return null;
        }
        return compXmlStringAt(bArr, i2 + LEW(bArr, i + (i3 * 4)));
    }

    private String compXmlStringAt(byte[] bArr, int i) {
        int i2 = ((bArr[i + 1] << 8) & 65280) | (bArr[i] & 255);
        byte[] bArr2 = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr2[i3] = bArr[i + 2 + (i3 * 2)];
        }
        return new String(bArr2);
    }

    private int LEW(byte[] bArr, int i) {
        return ((bArr[i + 3] << 24) & (-16777216)) | ((bArr[i + 2] << 16) & 16711680) | ((bArr[i + 1] << 8) & 65280) | (bArr[i] & 255);
    }
}
