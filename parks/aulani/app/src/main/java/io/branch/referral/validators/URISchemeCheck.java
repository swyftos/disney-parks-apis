package io.branch.referral.validators;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class URISchemeCheck extends IntegrationValidatorCheck {
    JSONObject branchAppConfig;
    BranchIntegrationModel integrationModel;
    String name = "URI Scheme";
    String uriSchemeNotSetInManifestErrorMessage = "No intent found for opening the app through uri Scheme. Please add the intent with URI scheme to your Android manifest.";
    String uriSchemeNotSetInBranchDashboardErrorMessage = "Uri Scheme to open your app is not specified in Branch dashboard. Please add URI scheme in Branch dashboard.";
    String uriSchemesDoNotMatchErrorMessage = "Uri scheme specified in Branch dashboard doesn't match with the deep link intent in manifest file.";
    String moreInfoLinkApp = IntegrationValidatorConstants.uriSchemeAppMoreInfoDocsLink;
    String moreInfoLinkDashboard = IntegrationValidatorConstants.uriSchemeDashboardMoreInfoDocsLink;

    public URISchemeCheck(BranchIntegrationModel branchIntegrationModel, JSONObject jSONObject) {
        super.name = "URI Scheme";
        this.errorMessage = "";
        this.moreInfoLink = this.moreInfoLinkApp;
        this.integrationModel = branchIntegrationModel;
        this.branchAppConfig = jSONObject;
    }

    @Override // io.branch.referral.validators.IntegrationValidatorCheck
    public boolean RunTests(Context context) {
        String strSubstring = this.branchAppConfig.optString("android_uri_scheme").substring(0, this.branchAppConfig.optString("android_uri_scheme").length() - 3);
        String strCheckBranchKey = checkBranchKey(this.integrationModel.deeplinkUriScheme.keys(), strSubstring);
        boolean zIsEmpty = TextUtils.isEmpty(strSubstring);
        boolean z = checkIfIntentAddedForURIScheme(this.branchAppConfig.optString("android_uri_scheme")) && this.integrationModel.appSettingsAvailable;
        boolean zEquals = strSubstring.trim().equals(strCheckBranchKey.trim());
        if (zIsEmpty) {
            this.errorMessage = this.uriSchemeNotSetInBranchDashboardErrorMessage;
            this.moreInfoLink = this.moreInfoLinkDashboard;
        } else if (!z) {
            this.errorMessage = this.uriSchemeNotSetInManifestErrorMessage;
            this.moreInfoLink = this.moreInfoLinkApp;
        } else if (!zEquals) {
            this.errorMessage = this.uriSchemesDoNotMatchErrorMessage;
            this.moreInfoLink = this.moreInfoLinkApp;
        }
        return zEquals && !zIsEmpty && z;
    }

    private String checkBranchKey(Iterator<String> it, String str) {
        String strReplace = str.replace("://", "");
        while (it.hasNext()) {
            String next = it.next();
            if (strReplace.equals(next)) {
                return next;
            }
        }
        return "";
    }

    @Override // io.branch.referral.validators.IntegrationValidatorCheck
    public String GetOutput(Context context, boolean z) {
        return super.GetOutput(context, RunTests(context));
    }

    private boolean checkIfIntentAddedForURIScheme(String str) {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (TextUtils.isEmpty(host)) {
            host = TtmlNode.TEXT_EMPHASIS_MARK_OPEN;
        }
        if (this.integrationModel.deeplinkUriScheme == null) {
            return false;
        }
        Iterator<String> itKeys = this.integrationModel.deeplinkUriScheme.keys();
        boolean z = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (scheme != null && scheme.equals(next)) {
                JSONArray jSONArrayOptJSONArray = this.integrationModel.deeplinkUriScheme.optJSONArray(next);
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    return true;
                }
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    if (host != null && host.equals(jSONArrayOptJSONArray.optString(i))) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }
}
