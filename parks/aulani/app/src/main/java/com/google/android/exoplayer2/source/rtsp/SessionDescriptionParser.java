package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTableDecoder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Strings;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
final class SessionDescriptionParser {
    private static final String ATTRIBUTE_TYPE = "a";
    private static final String BANDWIDTH_TYPE = "b";
    private static final String CONNECTION_TYPE = "c";
    private static final String EMAIL_TYPE = "e";
    private static final String INFORMATION_TYPE = "i";
    private static final String KEY_TYPE = "k";
    private static final String MEDIA_TYPE = "m";
    private static final String ORIGIN_TYPE = "o";
    private static final String PHONE_NUMBER_TYPE = "p";
    private static final String REPEAT_TYPE = "r";
    private static final String SESSION_TYPE = "s";
    private static final String TIMING_TYPE = "t";
    private static final String URI_TYPE = "u";
    private static final String VERSION_TYPE = "v";
    private static final String ZONE_TYPE = "z";
    private static final Pattern SDP_LINE_PATTERN = Pattern.compile("([a-z])=\\s?(.+)");
    private static final Pattern ATTRIBUTE_PATTERN = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::(.*))?");
    private static final Pattern MEDIA_DESCRIPTION_PATTERN = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    public static SessionDescription parse(String str) throws ParserException {
        String str2;
        SessionDescription.Builder builder = new SessionDescription.Builder();
        MediaDescription.Builder mediaDescriptionLine = null;
        for (String str3 : RtspMessageUtil.splitRtspMessageBody(str)) {
            if (!"".equals(str3)) {
                Matcher matcher = SDP_LINE_PATTERN.matcher(str3);
                if (!matcher.matches()) {
                    throw ParserException.createForMalformedManifest("Malformed SDP line: " + str3, null);
                }
                String str4 = (String) Assertions.checkNotNull(matcher.group(1));
                String str5 = (String) Assertions.checkNotNull(matcher.group(2));
                switch (str4.hashCode()) {
                    case 97:
                        if (str4.equals("a")) {
                            Matcher matcher2 = ATTRIBUTE_PATTERN.matcher(str5);
                            if (!matcher2.matches()) {
                                throw ParserException.createForMalformedManifest("Malformed Attribute line: " + str3, null);
                            }
                            String str6 = (String) Assertions.checkNotNull(matcher2.group(1));
                            String strNullToEmpty = Strings.nullToEmpty(matcher2.group(2));
                            if (mediaDescriptionLine == null) {
                                builder.addAttribute(str6, strNullToEmpty);
                            } else {
                                mediaDescriptionLine.addAttribute(str6, strNullToEmpty);
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 98:
                        if (str4.equals(BANDWIDTH_TYPE)) {
                            String[] strArrSplit = Util.split(str5, ":\\s?");
                            Assertions.checkArgument(strArrSplit.length == 2);
                            int i = Integer.parseInt(strArrSplit[1]);
                            if (mediaDescriptionLine == null) {
                                builder.setBitrate(i * 1000);
                            } else {
                                mediaDescriptionLine.setBitrate(i * 1000);
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 99:
                        if (!str4.equals(CONNECTION_TYPE)) {
                            continue;
                        } else if (mediaDescriptionLine == null) {
                            builder.setConnection(str5);
                        } else {
                            mediaDescriptionLine.setConnection(str5);
                        }
                        break;
                    case 100:
                    case 102:
                    case 103:
                    case 104:
                    case 106:
                    case 108:
                    case 110:
                    case 113:
                    case 119:
                    case 120:
                    case 121:
                    default:
                        continue;
                    case 101:
                        if (str4.equals(EMAIL_TYPE)) {
                            builder.setEmailAddress(str5);
                        } else {
                            continue;
                        }
                        break;
                    case 105:
                        if (!str4.equals("i")) {
                            continue;
                        } else if (mediaDescriptionLine == null) {
                            builder.setSessionInfo(str5);
                        } else {
                            mediaDescriptionLine.setMediaTitle(str5);
                        }
                        break;
                    case 107:
                        if (!str4.equals(KEY_TYPE)) {
                            continue;
                        } else if (mediaDescriptionLine == null) {
                            builder.setKey(str5);
                        } else {
                            mediaDescriptionLine.setKey(str5);
                        }
                        break;
                    case 109:
                        if (str4.equals(MEDIA_TYPE)) {
                            if (mediaDescriptionLine != null) {
                                addMediaDescriptionToSession(builder, mediaDescriptionLine);
                            }
                            mediaDescriptionLine = parseMediaDescriptionLine(str5);
                        } else {
                            continue;
                        }
                        break;
                    case 111:
                        if (str4.equals(ORIGIN_TYPE)) {
                            builder.setOrigin(str5);
                        } else {
                            continue;
                        }
                        break;
                    case 112:
                        if (str4.equals("p")) {
                            builder.setPhoneNumber(str5);
                        } else {
                            continue;
                        }
                        break;
                    case 114:
                        str2 = REPEAT_TYPE;
                        break;
                    case 115:
                        if (str4.equals("s")) {
                            builder.setSessionName(str5);
                        } else {
                            continue;
                        }
                        break;
                    case AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID /* 116 */:
                        if (str4.equals(TIMING_TYPE)) {
                            builder.setTiming(str5);
                        } else {
                            continue;
                        }
                        break;
                    case 117:
                        if (str4.equals(URI_TYPE)) {
                            builder.setUri(Uri.parse(str5));
                        } else {
                            continue;
                        }
                        break;
                    case 118:
                        if (str4.equals("v")) {
                            if (!SessionDescription.SUPPORTED_SDP_VERSION.equals(str5)) {
                                throw ParserException.createForMalformedManifest(String.format("SDP version %s is not supported.", str5), null);
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 122:
                        str2 = ZONE_TYPE;
                        break;
                }
                str4.equals(str2);
            }
        }
        if (mediaDescriptionLine != null) {
            addMediaDescriptionToSession(builder, mediaDescriptionLine);
        }
        try {
            return builder.build();
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw ParserException.createForMalformedManifest(null, e);
        }
    }

    private static void addMediaDescriptionToSession(SessionDescription.Builder builder, MediaDescription.Builder builder2) throws ParserException {
        try {
            builder.addMediaDescription(builder2.build());
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw ParserException.createForMalformedManifest(null, e);
        }
    }

    private static MediaDescription.Builder parseMediaDescriptionLine(String str) throws ParserException {
        Matcher matcher = MEDIA_DESCRIPTION_PATTERN.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.createForMalformedManifest("Malformed SDP media description line: " + str, null);
        }
        try {
            return new MediaDescription.Builder((String) Assertions.checkNotNull(matcher.group(1)), Integer.parseInt((String) Assertions.checkNotNull(matcher.group(2))), (String) Assertions.checkNotNull(matcher.group(3)), Integer.parseInt((String) Assertions.checkNotNull(matcher.group(4))));
        } catch (NumberFormatException e) {
            throw ParserException.createForMalformedManifest("Malformed SDP media description line: " + str, e);
        }
    }

    private SessionDescriptionParser() {
    }
}
