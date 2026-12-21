package io.cucumber.cucumberexpressions;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class ParameterTypeMatcher implements Comparable {
    private final Matcher matcher;
    private final ParameterType parameterType;
    private final int textLength;

    public ParameterTypeMatcher(ParameterType parameterType, Matcher matcher, int i) {
        this.parameterType = parameterType;
        this.matcher = matcher;
        this.textLength = i;
    }

    public boolean advanceToAndFind(int i) {
        this.matcher.region(i, this.textLength);
        while (this.matcher.find()) {
            if (!group().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public int start() {
        return this.matcher.start();
    }

    public String group() {
        return this.matcher.group();
    }

    @Override // java.lang.Comparable
    public int compareTo(ParameterTypeMatcher parameterTypeMatcher) {
        int iCompare = Integer.compare(start(), parameterTypeMatcher.start());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Integer.compare(parameterTypeMatcher.group().length(), group().length());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        return 0;
    }

    public ParameterType getParameterType() {
        return this.parameterType;
    }
}
