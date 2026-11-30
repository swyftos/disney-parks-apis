package br.com.rsmarques.flutter_branch_sdk;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.QRCode.BranchQRCode;
import io.branch.referral.util.AdType;
import io.branch.referral.util.BRANCH_STANDARD_EVENT;
import io.branch.referral.util.BranchContentSchema;
import io.branch.referral.util.BranchEvent;
import io.branch.referral.util.ContentMetadata;
import io.branch.referral.util.CurrencyType;
import io.branch.referral.util.LinkProperties;
import io.branch.referral.util.ProductCategory;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class FlutterBranchSdkHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    BranchUniversalObject convertToBUO(HashMap<String, Object> map) {
        BranchUniversalObject branchUniversalObject = new BranchUniversalObject();
        branchUniversalObject.setCanonicalIdentifier((String) Objects.requireNonNull((String) map.get("canonicalIdentifier")));
        if (map.containsKey("canonicalUrl")) {
            branchUniversalObject.setCanonicalUrl((String) Objects.requireNonNull(map.get("canonicalUrl")));
        }
        if (map.containsKey("title")) {
            branchUniversalObject.setTitle((String) Objects.requireNonNull(map.get("title")));
        }
        if (map.containsKey("contentDescription")) {
            branchUniversalObject.setContentDescription((String) map.get("contentDescription"));
        }
        if (map.containsKey("imageUrl")) {
            branchUniversalObject.setContentImageUrl((String) Objects.requireNonNull(map.get("imageUrl")));
        }
        if (map.containsKey("keywords")) {
            branchUniversalObject.addKeyWords((ArrayList) map.get("keywords"));
        }
        if (map.containsKey("expirationDate")) {
            branchUniversalObject.setContentExpiration(new Date(((Long) Objects.requireNonNull(map.get("expirationDate"))).longValue()));
        }
        if (map.containsKey("locallyIndex")) {
            if (((Boolean) Objects.requireNonNull(map.get("locallyIndex"))).booleanValue()) {
                branchUniversalObject.setLocalIndexMode(BranchUniversalObject.CONTENT_INDEX_MODE.PUBLIC);
            } else {
                branchUniversalObject.setLocalIndexMode(BranchUniversalObject.CONTENT_INDEX_MODE.PRIVATE);
            }
        }
        if (map.containsKey("publiclyIndex")) {
            if (((Boolean) Objects.requireNonNull(map.get("publiclyIndex"))).booleanValue()) {
                branchUniversalObject.setContentIndexingMode(BranchUniversalObject.CONTENT_INDEX_MODE.PUBLIC);
            } else {
                branchUniversalObject.setContentIndexingMode(BranchUniversalObject.CONTENT_INDEX_MODE.PRIVATE);
            }
        }
        if (map.containsKey("contentMetadata")) {
            HashMap map2 = (HashMap) map.get("contentMetadata");
            ContentMetadata contentMetadata = new ContentMetadata();
            if (map2 != null) {
                if (map2.containsKey("quantity")) {
                    contentMetadata.setQuantity(Double.valueOf(((Double) Objects.requireNonNull(map2.get("quantity"))).doubleValue()));
                }
                if (map2.containsKey("price") && map2.containsKey("currency")) {
                    contentMetadata.setPrice(Double.valueOf(((Double) Objects.requireNonNull(map2.get("price"))).doubleValue()), CurrencyType.getValue((String) map2.get("currency")));
                }
                if (map2.containsKey("rating_average") || map2.containsKey("rating_count") || map2.containsKey("rating_max") || map2.containsKey("rating")) {
                    contentMetadata.setRating(map2.containsKey("rating") ? Double.valueOf(((Double) Objects.requireNonNull(map2.get("rating"))).doubleValue()) : null, map2.containsKey("rating_average") ? Double.valueOf(((Double) Objects.requireNonNull(map2.get("rating_average"))).doubleValue()) : null, map2.containsKey("rating_max") ? Double.valueOf(((Double) Objects.requireNonNull(map2.get("rating_max"))).doubleValue()) : null, map2.containsKey("rating_count") ? (Integer) map2.get("rating_count") : null);
                }
                if (map2.containsKey("latitude") && map2.containsKey("longitude")) {
                    contentMetadata.setLocation(Double.valueOf(((Double) Objects.requireNonNull(map2.get("latitude"))).doubleValue()), Double.valueOf(((Double) Objects.requireNonNull(map2.get("longitude"))).doubleValue()));
                }
                if (map2.containsKey("address_street") || map2.containsKey("address_city") || map2.containsKey("address_region") || map2.containsKey("address_country") || map2.containsKey("address_postal_code")) {
                    contentMetadata.setAddress((String) map2.get("address_street"), (String) map2.get("address_city"), (String) map2.get("address_region"), (String) map2.get("address_country"), (String) map2.get("address_postal_code"));
                }
                if (map2.containsKey("content_schema")) {
                    contentMetadata.setContentSchema(BranchContentSchema.getValue((String) map2.get("content_schema")));
                }
                if (map2.containsKey("sku")) {
                    contentMetadata.setSku((String) map2.get("sku"));
                }
                if (map2.containsKey("product_name")) {
                    contentMetadata.setProductName((String) map2.get("product_name"));
                }
                if (map2.containsKey("product_brand")) {
                    contentMetadata.setProductBrand((String) map2.get("product_brand"));
                }
                if (map2.containsKey("product_category")) {
                    contentMetadata.setProductCategory(ProductCategory.getValue((String) map2.get("product_category")));
                }
                if (map2.containsKey("product_variant")) {
                    contentMetadata.setProductVariant((String) map2.get("product_variant"));
                }
                if (map2.containsKey("condition")) {
                    contentMetadata.setProductCondition(ContentMetadata.CONDITION.getValue((String) map2.get("product_category")));
                }
                if (map2.containsKey("image_captions")) {
                    ArrayList arrayList = (ArrayList) map2.get("image_captions");
                    for (int i = 0; i < ((ArrayList) Objects.requireNonNull(arrayList)).size(); i++) {
                        contentMetadata.addImageCaptions(new String[]{(String) arrayList.get(i)});
                    }
                }
                if (map2.containsKey("customMetadata")) {
                    for (Map.Entry entry : ((HashMap) Objects.requireNonNull(map2.get("customMetadata"))).entrySet()) {
                        contentMetadata.addCustomMetadata((String) entry.getKey(), entry.getValue().toString());
                    }
                }
                branchUniversalObject.setContentMetadata(contentMetadata);
            }
        }
        return branchUniversalObject;
    }

    LinkProperties convertToLinkProperties(HashMap<String, Object> map) {
        LinkProperties linkProperties = new LinkProperties();
        if (map.containsKey("channel")) {
            linkProperties.setChannel((String) map.get("channel"));
        }
        if (map.containsKey("feature")) {
            linkProperties.setFeature((String) map.get("feature"));
        }
        if (map.containsKey("campaign")) {
            linkProperties.setCampaign((String) map.get("campaign"));
        }
        if (map.containsKey("stage")) {
            linkProperties.setStage((String) map.get("stage"));
        }
        if (map.containsKey("alias")) {
            linkProperties.setAlias((String) map.get("alias"));
        }
        if (map.containsKey("matchDuration")) {
            linkProperties.setDuration(((Integer) Objects.requireNonNull(map.get("matchDuration"))).intValue());
        }
        if (map.containsKey("tags")) {
            ArrayList arrayList = (ArrayList) map.get("tags");
            for (int i = 0; i < ((ArrayList) Objects.requireNonNull(arrayList)).size(); i++) {
                linkProperties.addTag((String) arrayList.get(i));
            }
        }
        if (map.containsKey("controlParams")) {
            for (Map.Entry entry : ((HashMap) Objects.requireNonNull(map.get("controlParams"))).entrySet()) {
                linkProperties.addControlParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return linkProperties;
    }

    BranchEvent convertToEvent(HashMap<String, Object> map) {
        BranchEvent branchEvent;
        if (((Boolean) Objects.requireNonNull(map.get("isStandardEvent"))).booleanValue()) {
            branchEvent = new BranchEvent(BRANCH_STANDARD_EVENT.valueOf((String) map.get("eventName")));
        } else {
            branchEvent = new BranchEvent((String) map.get("eventName"));
        }
        if (map.containsKey("transactionID")) {
            branchEvent.setTransactionID((String) map.get("transactionID"));
        }
        if (map.containsKey("currency")) {
            branchEvent.setCurrency(CurrencyType.getValue((String) map.get("currency")));
        }
        if (map.containsKey("revenue")) {
            branchEvent.setRevenue(((Double) Objects.requireNonNull(map.get("revenue"))).doubleValue());
        }
        if (map.containsKey("shipping")) {
            branchEvent.setShipping(((Double) Objects.requireNonNull(map.get("shipping"))).doubleValue());
        }
        if (map.containsKey("tax")) {
            branchEvent.setTax(((Double) Objects.requireNonNull(map.get("tax"))).doubleValue());
        }
        if (map.containsKey("coupon")) {
            branchEvent.setCoupon((String) map.get("coupon"));
        }
        if (map.containsKey("affiliation")) {
            branchEvent.setAffiliation((String) map.get("affiliation"));
        }
        if (map.containsKey("eventDescription")) {
            branchEvent.setDescription((String) map.get("eventDescription"));
        }
        if (map.containsKey("searchQuery")) {
            branchEvent.setSearchQuery((String) map.get("searchQuery"));
        }
        if (map.containsKey("adType")) {
            branchEvent.setAdType(convertToAdType((String) Objects.requireNonNull(map.get("adType"))));
        }
        if (map.containsKey("customData")) {
            for (Map.Entry entry : ((HashMap) Objects.requireNonNull(map.get("customData"))).entrySet()) {
                branchEvent.addCustomDataProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (map.containsKey("alias")) {
            branchEvent.setCustomerEventAlias((String) map.get("alias"));
        }
        return branchEvent;
    }

    BranchQRCode convertToQRCode(HashMap<String, Object> map) {
        BranchQRCode branchQRCode = new BranchQRCode();
        if (map.containsKey(ComposeSessionReplayConstants.CSS.WIDTH)) {
            branchQRCode.setWidth(Integer.valueOf(((Integer) Objects.requireNonNull(map.get(ComposeSessionReplayConstants.CSS.WIDTH))).intValue()));
        }
        if (map.containsKey("margin")) {
            branchQRCode.setMargin(Integer.valueOf(((Integer) Objects.requireNonNull(map.get("margin"))).intValue()));
        }
        if (map.containsKey("codeColor")) {
            branchQRCode.setCodeColor((String) Objects.requireNonNull(map.get("codeColor")));
        }
        if (map.containsKey(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
            branchQRCode.setBackgroundColor((String) Objects.requireNonNull(map.get(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)));
        }
        if (map.containsKey("imageFormat")) {
            if (((String) map.get("imageFormat")).equals("JPEG")) {
                branchQRCode.setImageFormat(BranchQRCode.BranchImageFormat.JPEG);
            } else {
                branchQRCode.setImageFormat(BranchQRCode.BranchImageFormat.PNG);
            }
        }
        if (map.containsKey("centerLogoUrl")) {
            branchQRCode.setCenterLogo((String) Objects.requireNonNull(map.get("centerLogoUrl")));
        }
        return branchQRCode;
    }

    AdType convertToAdType(String str) {
        str.hashCode();
        switch (str) {
            case "NATIVE":
                return AdType.NATIVE;
            case "INTERSTITIAL":
                return AdType.INTERSTITIAL;
            case "REWARDED_VIDEO":
                return AdType.REWARDED_VIDEO;
            case "BANNER":
                return AdType.BANNER;
            default:
                throw new IllegalStateException("Unexpected value: " + str);
        }
    }

    Map<String, Object> paramsToMap(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objParamsToMap = jSONObject.get(next);
            if (objParamsToMap instanceof JSONArray) {
                objParamsToMap = jsonArrayToList((JSONArray) objParamsToMap);
            } else if (objParamsToMap instanceof JSONObject) {
                objParamsToMap = paramsToMap((JSONObject) objParamsToMap);
            }
            map.put(next, objParamsToMap);
        }
        return map;
    }

    List<Object> jsonArrayToList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objParamsToMap = jSONArray.get(i);
            if (objParamsToMap instanceof JSONArray) {
                objParamsToMap = jsonArrayToList((JSONArray) objParamsToMap);
            } else if (objParamsToMap instanceof JSONObject) {
                objParamsToMap = paramsToMap((JSONObject) objParamsToMap);
            }
            arrayList.add(objParamsToMap);
        }
        return arrayList;
    }
}
