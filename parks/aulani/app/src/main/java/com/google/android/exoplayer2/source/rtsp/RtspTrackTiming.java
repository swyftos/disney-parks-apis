package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.github.jknack.handlebars.io.TemplateLoader;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
final class RtspTrackTiming {
    public final long rtpTimestamp;
    public final int sequenceNumber;
    public final Uri uri;

    public static ImmutableList<RtspTrackTiming> parseTrackTiming(String str, Uri uri) throws ParserException {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        String[] strArrSplit = Util.split(str, ",");
        int length = strArrSplit.length;
        int i = 0;
        while (i < length) {
            String str2 = strArrSplit[i];
            String[] strArrSplit2 = Util.split(str2, ";");
            int length2 = strArrSplit2.length;
            int i2 = i;
            long j = C.TIME_UNSET;
            int i3 = 0;
            Uri uriResolveUri = null;
            int i4 = -1;
            while (true) {
                if (i3 < length2) {
                    String str3 = strArrSplit2[i3];
                    try {
                        String[] strArrSplitAtFirst = Util.splitAtFirst(str3, "=");
                        String str4 = strArrSplitAtFirst[0];
                        String str5 = strArrSplitAtFirst[1];
                        int iHashCode = str4.hashCode();
                        String[] strArr = strArrSplit;
                        if (iHashCode != 113759) {
                            if (iHashCode != 116079) {
                                if (iHashCode == 1524180539 && str4.equals("rtptime")) {
                                    j = Long.parseLong(str5);
                                    i3++;
                                    strArrSplit = strArr;
                                } else {
                                    throw ParserException.createForMalformedManifest(str4, null);
                                }
                            } else if (str4.equals(ImagesContract.URL)) {
                                uriResolveUri = resolveUri(str5, uri);
                                i3++;
                                strArrSplit = strArr;
                            } else {
                                throw ParserException.createForMalformedManifest(str4, null);
                            }
                        } else if (str4.equals("seq")) {
                            i4 = Integer.parseInt(str5);
                            i3++;
                            strArrSplit = strArr;
                        } else {
                            throw ParserException.createForMalformedManifest(str4, null);
                        }
                    } catch (Exception e) {
                        throw ParserException.createForMalformedManifest(str3, e);
                    }
                } else {
                    String[] strArr2 = strArrSplit;
                    if (uriResolveUri == null || uriResolveUri.getScheme() == null || (i4 == -1 && j == C.TIME_UNSET)) {
                        throw ParserException.createForMalformedManifest(str2, null);
                    }
                    builder.add(new RtspTrackTiming(j, i4, uriResolveUri));
                    i = i2 + 1;
                    strArrSplit = strArr2;
                }
            }
        }
        return builder.build();
    }

    static Uri resolveUri(String str, Uri uri) {
        Assertions.checkArgument(((String) Assertions.checkNotNull(uri.getScheme())).equals("rtsp"));
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        Uri uri3 = Uri.parse("rtsp://" + str);
        String string = uri.toString();
        if (((String) Assertions.checkNotNull(uri3.getHost())).equals(uri.getHost())) {
            return uri3;
        }
        if (!string.endsWith(TemplateLoader.DEFAULT_PREFIX)) {
            return UriUtil.resolveToUri(string + TemplateLoader.DEFAULT_PREFIX, str);
        }
        return UriUtil.resolveToUri(string, str);
    }

    private RtspTrackTiming(long j, int i, Uri uri) {
        this.rtpTimestamp = j;
        this.sequenceNumber = i;
        this.uri = uri;
    }
}
