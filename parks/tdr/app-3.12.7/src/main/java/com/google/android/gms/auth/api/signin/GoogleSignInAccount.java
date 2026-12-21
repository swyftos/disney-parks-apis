package com.google.android.gms.auth.api.signin;

import A4.d;
import A4.g;
import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p305x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Deprecated
public class GoogleSignInAccount extends p305x4.a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f26257n = g.d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f26258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f26260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f26261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f26262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Uri f26263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f26264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f26265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f26266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final List f26267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f26268k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f26269l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f26270m = new HashSet();

    GoogleSignInAccount(int i10, String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, List list, String str7, String str8) {
        this.f26258a = i10;
        this.f26259b = str;
        this.f26260c = str2;
        this.f26261d = str3;
        this.f26262e = str4;
        this.f26263f = uri;
        this.f26264g = str5;
        this.f26265h = j10;
        this.f26266i = str6;
        this.f26267j = list;
        this.f26268k = str7;
        this.f26269l = str8;
    }

    public static GoogleSignInAccount g0(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l10, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l10.longValue(), C2608m.f(str7), new ArrayList((Collection) C2608m.l(set)), str5, str6);
    }

    public static GoogleSignInAccount h0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j10 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        GoogleSignInAccount googleSignInAccountG0 = g0(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j10), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountG0.f26264g = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountG0;
    }

    public String X() {
        return this.f26262e;
    }

    public String Y() {
        return this.f26261d;
    }

    public String Z() {
        return this.f26269l;
    }

    public String a0() {
        return this.f26268k;
    }

    public String b0() {
        return this.f26259b;
    }

    public String c0() {
        return this.f26260c;
    }

    public Uri d0() {
        return this.f26263f;
    }

    public Set<Scope> e0() {
        HashSet hashSet = new HashSet(this.f26267j);
        hashSet.addAll(this.f26270m);
        return hashSet;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f26266i.equals(this.f26266i) && googleSignInAccount.e0().equals(e0());
    }

    public String f0() {
        return this.f26264g;
    }

    public Account h() {
        String str = this.f26261d;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    public int hashCode() {
        return ((this.f26266i.hashCode() + 527) * 31) + e0().hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = b.a(parcel);
        b.n(parcel, 1, this.f26258a);
        b.u(parcel, 2, b0(), false);
        b.u(parcel, 3, c0(), false);
        b.u(parcel, 4, Y(), false);
        b.u(parcel, 5, X(), false);
        b.s(parcel, 6, d0(), i10, false);
        b.u(parcel, 7, f0(), false);
        b.q(parcel, 8, this.f26265h);
        b.u(parcel, 9, this.f26266i, false);
        b.y(parcel, 10, this.f26267j, false);
        b.u(parcel, 11, a0(), false);
        b.u(parcel, 12, Z(), false);
        b.b(parcel, iA);
    }
}
