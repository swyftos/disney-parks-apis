package com.venuenext.vncoredata.data.http;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.util.Base64;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.http.NameValuePair;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class OAuth {
    private static final PercentEncode ESCAPER = new PercentEncode(PercentEncode.ENCODE_OAUTH, false);

    @SuppressLint({"TrulyRandom"})
    private static final SecureRandom RANDOM = new SecureRandom();
    protected static String m_Realm = "";
    protected static String m_Version = "1.0";
    protected String m_ClientKey;
    protected String m_ClientSecret;
    protected String m_Token;
    protected String m_TokenSecret;

    public static class ParameterPair implements NameValuePair, Comparable<ParameterPair> {
        String m_Name;
        String m_Value;

        public ParameterPair(String str, String str2) {
            this.m_Name = str;
            this.m_Value = str2;
        }

        @Override // org.apache.http.NameValuePair
        public String getName() {
            return this.m_Name;
        }

        @Override // org.apache.http.NameValuePair
        public String getValue() {
            return this.m_Value;
        }

        @Override // java.lang.Comparable
        public int compareTo(ParameterPair parameterPair) {
            int iCompareTo = this.m_Name.compareTo(parameterPair.getName());
            return iCompareTo == 0 ? this.m_Value.compareTo(parameterPair.getValue()) : iCompareTo;
        }
    }

    public static class ParameterPairs extends ArrayList<ParameterPair> {
        private static final long serialVersionUID = 1;

        public void add(String str, String str2) {
            super.add(new ParameterPair(str, str2));
        }

        public void addIfValueNotNull(String str, String str2) {
            if (str2 == null || str2.length() <= 0) {
                return;
            }
            add(str, str2);
        }
    }

    public OAuth() {
    }

    public static void addUrlParameters(ParameterPairs parameterPairs, String str) {
        if (str != null) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                parameterPairs.add(new ParameterPair(strArrSplit[0], strArrSplit.length > 1 ? strArrSplit[1] : Utils.Str.EMPTY_STRING));
            }
        }
    }

    private static void appendParameter(StringBuilder sb, String str, String str2) {
        if (str2 != null) {
            sb.append(' ');
            sb.append(escape(str));
            sb.append("=\"");
            sb.append(escape(str2));
            sb.append("\",");
        }
    }

    public static String computeSHA1(byte[] bArr) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(bArr, 0, bArr.length);
        return Base64.encodeToString(messageDigest.digest(), 2);
    }

    public static void decodeUrlParameters(ParameterPairs parameterPairs, String str) throws UnsupportedEncodingException {
        if (str != null) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                parameterPairs.add(new ParameterPair(URLDecoder.decode(strArrSplit[0], Constants.UTF_8), strArrSplit.length > 1 ? URLDecoder.decode(strArrSplit[1], Constants.UTF_8) : Utils.Str.EMPTY_STRING));
            }
        }
    }

    public static String escape(String str) {
        return ESCAPER.encode(str);
    }

    public String computeSignature(String str) throws GeneralSecurityException, UnsupportedEncodingException {
        return computeSignature(str.getBytes(Constants.UTF_8));
    }

    public String getAuthorizationHeader(String str, String str2, String str3, Map<String, String> map) throws GeneralSecurityException {
        String strComputeSignature;
        if (str2 == null || str2.isEmpty()) {
            throw new GeneralSecurityException("RequestURL not provided. Can't generate authorization header");
        }
        String hexString = Long.toHexString(Math.abs(RANDOM.nextLong()));
        String string = Long.toString(System.currentTimeMillis() / 1000);
        Uri uri = Uri.parse(str2);
        ParameterPairs parameterPairs = new ParameterPairs();
        parameterPairs.addIfValueNotNull("oauth_consumer_key", escape(this.m_ClientKey));
        parameterPairs.addIfValueNotNull("oauth_nonce", hexString);
        parameterPairs.addIfValueNotNull("oauth_signature_method", getMethod());
        parameterPairs.addIfValueNotNull("oauth_timestamp", string);
        parameterPairs.addIfValueNotNull("oauth_token", escape(this.m_Token));
        parameterPairs.addIfValueNotNull("oauth_version", m_Version);
        parameterPairs.addIfValueNotNull("oauth_body_hash", escape(str3));
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                parameterPairs.add(entry.getKey(), entry.getValue());
            }
        }
        addUrlParameters(parameterPairs, uri.getEncodedQuery());
        Collections.sort(parameterPairs);
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (ParameterPair parameterPair : parameterPairs) {
            if (z) {
                z = false;
            } else {
                sb.append('&');
            }
            sb.append(parameterPair.getName());
            String value = parameterPair.getValue();
            if (value != null && value.length() > 0) {
                sb.append('=');
                sb.append(value);
            }
        }
        String string2 = sb.toString();
        Uri.Builder builder = new Uri.Builder();
        String scheme = uri.getScheme();
        builder.scheme(scheme);
        builder.encodedPath(uri.getPath());
        int port = uri.getPort();
        if (port < 0 || ((Constants.HTTP_SCHEME.equals(scheme) && port == 80) || (Constants.HTTPS_SCHEME.equals(scheme) && port == 443))) {
            builder.authority(uri.getHost());
        } else {
            builder.encodedAuthority(uri.getHost() + ":" + port);
        }
        try {
            strComputeSignature = computeSignature(escape(str) + '&' + escape(builder.build().toString()) + '&' + escape(string2));
        } catch (UnsupportedEncodingException unused) {
            strComputeSignature = Utils.Str.EMPTY_STRING;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("OAuth");
        appendParameter(sb2, "realm", m_Realm);
        appendParameter(sb2, "oauth_body_hash", str3);
        appendParameter(sb2, "oauth_version", m_Version);
        appendParameter(sb2, "oauth_consumer_key", getClientKey());
        appendParameter(sb2, "oauth_token", getToken());
        appendParameter(sb2, "oauth_timestamp", string);
        appendParameter(sb2, "oauth_nonce", hexString);
        appendParameter(sb2, "oauth_signature_method", getMethod());
        appendParameter(sb2, "oauth_signature", strComputeSignature);
        return sb2.substring(0, sb2.length() - 1);
    }

    public String getClientKey() {
        return this.m_ClientKey;
    }

    public String getMethod() {
        return "HMAC-SHA1";
    }

    public String getToken() {
        return this.m_Token;
    }

    public OAuth(String str, String str2) {
        this.m_ClientKey = str;
        this.m_ClientSecret = str2;
    }

    public String computeSignature(byte[] bArr) throws GeneralSecurityException, UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder();
        String str = this.m_ClientSecret;
        if (str != null) {
            sb.append(ESCAPER.encode(str, Constants.UTF_8));
        }
        sb.append('&');
        String str2 = this.m_TokenSecret;
        if (str2 != null) {
            sb.append(ESCAPER.encode(str2, Constants.UTF_8));
        }
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(sb.toString().getBytes(Constants.UTF_8), "HmacSHA1"));
        return Base64.encodeToString(mac.doFinal(bArr), 2);
    }

    public static String computeSHA1(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        return computeSHA1(str.getBytes(Constants.UTF_8));
    }

    public OAuth(String str, String str2, String str3, String str4) {
        this.m_ClientKey = str;
        this.m_ClientSecret = str2;
        this.m_Token = str3;
        this.m_TokenSecret = str4;
    }

    public OAuth(OAuth oAuth, String str, String str2) {
        this.m_ClientKey = oAuth.getClientKey();
        this.m_ClientSecret = oAuth.m_ClientSecret;
        this.m_Token = str;
        this.m_TokenSecret = str2;
    }
}
