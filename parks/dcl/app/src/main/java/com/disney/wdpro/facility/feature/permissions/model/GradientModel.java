package com.disney.wdpro.facility.feature.permissions.model;

import com.go.disney.disneycruise.athome.utils.Constants;

/* JADX INFO: loaded from: classes3.dex */
public class GradientModel {
    private GradientDirection direction;
    private String endColor;
    private String startColor;

    public GradientModel(String str, String str2, GradientDirection gradientDirection) {
        this.startColor = str;
        this.endColor = str2;
        this.direction = gradientDirection;
    }

    private String makeHashString(String str) {
        if (str.charAt(0) == '#') {
            return str;
        }
        return Constants.NUMERAL + str;
    }

    public String getStartColor() {
        return makeHashString(this.startColor);
    }

    public String getEndColor() {
        return makeHashString(this.endColor);
    }

    public GradientDirection getDirection() {
        return this.direction;
    }
}
