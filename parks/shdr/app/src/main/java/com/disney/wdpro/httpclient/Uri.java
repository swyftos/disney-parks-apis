package com.disney.wdpro.httpclient;

import com.google.common.base.Ascii;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class Uri implements Comparable {
    public static final Uri EMPTY;
    private static final char[] HEX_DIGITS;
    private static final String NOT_CACHED = new String("NOT CACHED");

    private static abstract class AbstractHierarchicalUri extends Uri {
        private volatile String host;
        private volatile int port;

        private AbstractHierarchicalUri() {
            super();
            this.host = Uri.NOT_CACHED;
            this.port = -2;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((Uri) obj);
        }
    }

    static abstract class AbstractPart {
        volatile String decoded;
        volatile String encoded;

        AbstractPart(String str, String str2) {
            this.encoded = str;
            this.decoded = str2;
        }
    }

    public static final class Builder {
        private Part authority;
        private Part fragment;
        private Part opaquePart;
        private PathPart path;
        private Part query;
        private String scheme;

        private Builder appendQueryParameter(String str, String str2, String str3) {
            this.opaquePart = null;
            String str4 = Uri.encode(str, null) + "=" + Uri.encode(str2, null);
            Part part = this.query;
            if (part == null) {
                this.query = Part.fromEncoded(str4);
                return this;
            }
            String encoded = part.getEncoded();
            if (encoded == null || encoded.length() == 0) {
                this.query = Part.fromEncoded(str4);
                return this;
            }
            this.query = Part.fromEncoded(encoded + str3 + str4);
            return this;
        }

        private boolean hasSchemeOrAuthority() {
            if (this.scheme != null) {
                return true;
            }
            Part part = this.authority;
            return (part == null || part == Part.NULL) ? false : true;
        }

        public Builder appendEncodedPath(String str) {
            return path(PathPart.appendEncodedSegment(this.path, str));
        }

        public Builder appendPath(String str) {
            return path(PathPart.appendDecodedSegment(this.path, str));
        }

        public Builder appendQueryParameter(String str, String str2) {
            return appendQueryParameter(str, str2, "&");
        }

        Builder authority(Part part) {
            this.opaquePart = null;
            this.authority = part;
            return this;
        }

        public Uri build() {
            if (this.opaquePart != null) {
                if (this.scheme != null) {
                    return new OpaqueUri(this.scheme, this.opaquePart, this.fragment);
                }
                throw new UnsupportedOperationException("An opaque URI must have a scheme.");
            }
            PathPart pathPartMakeAbsolute = this.path;
            if (pathPartMakeAbsolute == null || pathPartMakeAbsolute == PathPart.NULL) {
                pathPartMakeAbsolute = PathPart.EMPTY;
            } else if (hasSchemeOrAuthority()) {
                pathPartMakeAbsolute = PathPart.makeAbsolute(pathPartMakeAbsolute);
            }
            return new HierarchicalUri(this.scheme, this.authority, pathPartMakeAbsolute, this.query, this.fragment);
        }

        Builder fragment(Part part) {
            this.fragment = part;
            return this;
        }

        Builder opaquePart(Part part) {
            this.opaquePart = part;
            return this;
        }

        Builder path(PathPart pathPart) {
            this.opaquePart = null;
            this.path = pathPart;
            return this;
        }

        Builder query(Part part) {
            this.opaquePart = null;
            this.query = part;
            return this;
        }

        public Builder scheme(String str) {
            this.scheme = str;
            return this;
        }

        public String toString() {
            return build().toString();
        }
    }

    private static class HierarchicalUri extends AbstractHierarchicalUri {
        private final Part authority;
        private final Part fragment;
        private final PathPart path;
        private final Part query;
        private final String scheme;
        private volatile String uriString;

        private HierarchicalUri(String str, Part part, PathPart pathPart, Part part2, Part part3) {
            super();
            this.uriString = Uri.NOT_CACHED;
            this.scheme = str;
            this.authority = Part.nonNull(part);
            this.path = pathPart == null ? PathPart.NULL : pathPart;
            this.query = Part.nonNull(part2);
            this.fragment = Part.nonNull(part3);
        }

        private void appendSspTo(StringBuilder sb) {
            String encoded = this.authority.getEncoded();
            if (encoded != null) {
                sb.append("//");
                sb.append(encoded);
            }
            String encoded2 = this.path.getEncoded();
            if (encoded2 != null) {
                sb.append(encoded2);
            }
            if (this.query.isEmpty()) {
                return;
            }
            sb.append('?');
            sb.append(this.query.getEncoded());
        }

        private String makeUriString() {
            StringBuilder sb = new StringBuilder();
            String str = this.scheme;
            if (str != null) {
                sb.append(str);
                sb.append(':');
            }
            appendSspTo(sb);
            if (!this.fragment.isEmpty()) {
                sb.append('#');
                sb.append(this.fragment.getEncoded());
            }
            return sb.toString();
        }

        @Override // com.disney.wdpro.httpclient.Uri
        public Builder buildUpon() {
            return new Builder().scheme(this.scheme).authority(this.authority).path(this.path).query(this.query).fragment(this.fragment);
        }

        @Override // com.disney.wdpro.httpclient.Uri
        public String toString() {
            if (this.uriString != Uri.NOT_CACHED) {
                return this.uriString;
            }
            String strMakeUriString = makeUriString();
            this.uriString = strMakeUriString;
            return strMakeUriString;
        }
    }

    private static class OpaqueUri extends Uri {
        private volatile String cachedString;
        private final Part fragment;
        private final String scheme;
        private final Part ssp;

        private OpaqueUri(String str, Part part, Part part2) {
            super();
            this.cachedString = Uri.NOT_CACHED;
            this.scheme = str;
            this.ssp = part;
            this.fragment = part2 == null ? Part.NULL : part2;
        }

        @Override // com.disney.wdpro.httpclient.Uri
        public Builder buildUpon() {
            return new Builder().scheme(this.scheme).opaquePart(this.ssp).fragment(this.fragment);
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((Uri) obj);
        }

        public String getEncodedSchemeSpecificPart() {
            return this.ssp.getEncoded();
        }

        @Override // com.disney.wdpro.httpclient.Uri
        public String toString() {
            if (this.cachedString != Uri.NOT_CACHED) {
                return this.cachedString;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.scheme);
            sb.append(':');
            sb.append(getEncodedSchemeSpecificPart());
            if (!this.fragment.isEmpty()) {
                sb.append('#');
                sb.append(this.fragment.getEncoded());
            }
            String string = sb.toString();
            this.cachedString = string;
            return string;
        }
    }

    static class Part extends AbstractPart {
        static final Part NULL = new EmptyPart(null);
        static final Part EMPTY = new EmptyPart("");

        private static class EmptyPart extends Part {
            public EmptyPart(String str) {
                super(str, str);
            }

            @Override // com.disney.wdpro.httpclient.Uri.Part
            boolean isEmpty() {
                return true;
            }
        }

        private Part(String str, String str2) {
            super(str, str2);
        }

        static Part from(String str, String str2) {
            if (str == null) {
                return NULL;
            }
            if (str.length() == 0) {
                return EMPTY;
            }
            if (str2 == null) {
                return NULL;
            }
            return str2.length() == 0 ? EMPTY : new Part(str, str2);
        }

        static Part fromEncoded(String str) {
            return from(str, Uri.NOT_CACHED);
        }

        static Part nonNull(Part part) {
            return part == null ? NULL : part;
        }

        String getEncoded() {
            if (this.encoded != Uri.NOT_CACHED) {
                return this.encoded;
            }
            String strEncode = Uri.encode(this.decoded);
            this.encoded = strEncode;
            return strEncode;
        }

        boolean isEmpty() {
            return false;
        }
    }

    static class PathPart extends AbstractPart {
        static final PathPart NULL = new PathPart(null, null);
        static final PathPart EMPTY = new PathPart("", "");

        private PathPart(String str, String str2) {
            super(str, str2);
        }

        static PathPart appendDecodedSegment(PathPart pathPart, String str) {
            return appendEncodedSegment(pathPart, Uri.encode(str));
        }

        static PathPart appendEncodedSegment(PathPart pathPart, String str) {
            String str2;
            if (pathPart == null) {
                return fromEncoded("/" + str);
            }
            String encoded = pathPart.getEncoded();
            if (encoded == null) {
                encoded = "";
            }
            int length = encoded.length();
            if (length == 0) {
                str2 = "/" + str;
            } else if (encoded.charAt(length - 1) == '/') {
                str2 = encoded + str;
            } else {
                str2 = encoded + "/" + str;
            }
            return fromEncoded(str2);
        }

        static PathPart from(String str, String str2) {
            if (str == null) {
                return NULL;
            }
            return str.length() == 0 ? EMPTY : new PathPart(str, str2);
        }

        static PathPart fromEncoded(String str) {
            return from(str, Uri.NOT_CACHED);
        }

        static PathPart makeAbsolute(PathPart pathPart) {
            String str;
            String str2;
            boolean z = pathPart.encoded != Uri.NOT_CACHED;
            String str3 = z ? pathPart.encoded : pathPart.decoded;
            if (str3 == null || str3.length() == 0 || str3.startsWith("/")) {
                return pathPart;
            }
            if (z) {
                str = "/" + pathPart.encoded;
            } else {
                str = Uri.NOT_CACHED;
            }
            if (pathPart.decoded != Uri.NOT_CACHED) {
                str2 = "/" + pathPart.decoded;
            } else {
                str2 = Uri.NOT_CACHED;
            }
            return new PathPart(str, str2);
        }

        String getEncoded() {
            if (this.encoded != Uri.NOT_CACHED) {
                return this.encoded;
            }
            String strEncode = Uri.encode(this.decoded, "/");
            this.encoded = strEncode;
            return strEncode;
        }
    }

    private static class StringUri extends AbstractHierarchicalUri {
        private Part authority;
        private volatile int cachedFsi;
        private volatile int cachedSsi;
        private Part fragment;
        private PathPart path;
        private Part query;
        private volatile String scheme;
        private Part ssp;
        private final String uriString;

        private StringUri(String str) {
            super();
            this.cachedSsi = -2;
            this.cachedFsi = -2;
            this.scheme = Uri.NOT_CACHED;
            if (str == null) {
                throw new NullPointerException("uriString");
            }
            this.uriString = str;
        }

        private int findFragmentSeparator() {
            if (this.cachedFsi != -2) {
                return this.cachedFsi;
            }
            int iIndexOf = this.uriString.indexOf(35, findSchemeSeparator());
            this.cachedFsi = iIndexOf;
            return iIndexOf;
        }

        private int findSchemeSeparator() {
            if (this.cachedSsi != -2) {
                return this.cachedSsi;
            }
            int iIndexOf = this.uriString.indexOf(58);
            this.cachedSsi = iIndexOf;
            return iIndexOf;
        }

        private Part getAuthorityPart() {
            Part part = this.authority;
            if (part != null) {
                return part;
            }
            Part partFromEncoded = Part.fromEncoded(parseAuthority(this.uriString, findSchemeSeparator()));
            this.authority = partFromEncoded;
            return partFromEncoded;
        }

        private Part getFragmentPart() {
            Part part = this.fragment;
            if (part != null) {
                return part;
            }
            Part partFromEncoded = Part.fromEncoded(parseFragment());
            this.fragment = partFromEncoded;
            return partFromEncoded;
        }

        private PathPart getPathPart() {
            PathPart pathPart = this.path;
            if (pathPart != null) {
                return pathPart;
            }
            PathPart pathPartFromEncoded = PathPart.fromEncoded(parsePath());
            this.path = pathPartFromEncoded;
            return pathPartFromEncoded;
        }

        private Part getQueryPart() {
            Part part = this.query;
            if (part != null) {
                return part;
            }
            Part partFromEncoded = Part.fromEncoded(parseQuery());
            this.query = partFromEncoded;
            return partFromEncoded;
        }

        private Part getSsp() {
            Part part = this.ssp;
            if (part != null) {
                return part;
            }
            Part partFromEncoded = Part.fromEncoded(parseSsp());
            this.ssp = partFromEncoded;
            return partFromEncoded;
        }

        static String parseAuthority(String str, int i) {
            int length = str.length();
            int i2 = i + 2;
            if (length <= i2 || str.charAt(i + 1) != '/' || str.charAt(i2) != '/') {
                return null;
            }
            int i3 = i + 3;
            int i4 = i3;
            while (i4 < length) {
                char cCharAt = str.charAt(i4);
                if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?') {
                    break;
                }
                i4++;
            }
            return str.substring(i3, i4);
        }

        private String parseFragment() {
            int iFindFragmentSeparator = findFragmentSeparator();
            if (iFindFragmentSeparator == -1) {
                return null;
            }
            return this.uriString.substring(iFindFragmentSeparator + 1);
        }

        private String parsePath() {
            int i;
            String str = this.uriString;
            int iFindSchemeSeparator = findSchemeSeparator();
            if (iFindSchemeSeparator <= -1 || ((i = iFindSchemeSeparator + 1) != str.length() && str.charAt(i) == '/')) {
                return parsePath(str, iFindSchemeSeparator);
            }
            return null;
        }

        static String parsePath(String str, int i) {
            int i2;
            int length = str.length();
            int i3 = i + 2;
            if (length > i3 && str.charAt(i + 1) == '/' && str.charAt(i3) == '/') {
                i2 = i + 3;
                while (i2 < length) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == '#') {
                        return "";
                    }
                    if (cCharAt == '/') {
                        break;
                    }
                    if (cCharAt == '?') {
                        return "";
                    }
                    i2++;
                }
            } else {
                i2 = i + 1;
            }
            int i4 = i2;
            while (i4 < length) {
                char cCharAt2 = str.charAt(i4);
                if (cCharAt2 == '#' || cCharAt2 == '?') {
                    break;
                }
                i4++;
            }
            return str.substring(i2, i4);
        }

        private String parseQuery() {
            int iIndexOf = this.uriString.indexOf(63, findSchemeSeparator());
            if (iIndexOf == -1) {
                return null;
            }
            int iFindFragmentSeparator = findFragmentSeparator();
            if (iFindFragmentSeparator == -1) {
                return this.uriString.substring(iIndexOf + 1);
            }
            if (iFindFragmentSeparator < iIndexOf) {
                return null;
            }
            return this.uriString.substring(iIndexOf + 1, iFindFragmentSeparator);
        }

        private String parseScheme() {
            int iFindSchemeSeparator = findSchemeSeparator();
            if (iFindSchemeSeparator == -1) {
                return null;
            }
            return this.uriString.substring(0, iFindSchemeSeparator);
        }

        private String parseSsp() {
            int iFindSchemeSeparator = findSchemeSeparator();
            int iFindFragmentSeparator = findFragmentSeparator();
            return iFindFragmentSeparator == -1 ? this.uriString.substring(iFindSchemeSeparator + 1) : this.uriString.substring(iFindSchemeSeparator + 1, iFindFragmentSeparator);
        }

        @Override // com.disney.wdpro.httpclient.Uri
        public Builder buildUpon() {
            return isHierarchical() ? new Builder().scheme(getScheme()).authority(getAuthorityPart()).path(getPathPart()).query(getQueryPart()).fragment(getFragmentPart()) : new Builder().scheme(getScheme()).opaquePart(getSsp()).fragment(getFragmentPart());
        }

        public String getScheme() {
            if (this.scheme != Uri.NOT_CACHED) {
                return this.scheme;
            }
            String scheme = parseScheme();
            this.scheme = scheme;
            return scheme;
        }

        public boolean isHierarchical() {
            int iFindSchemeSeparator = findSchemeSeparator();
            if (iFindSchemeSeparator == -1) {
                return true;
            }
            int i = iFindSchemeSeparator + 1;
            return this.uriString.length() != i && this.uriString.charAt(i) == '/';
        }

        @Override // com.disney.wdpro.httpclient.Uri
        public String toString() {
            return this.uriString;
        }
    }

    static {
        Part part = Part.NULL;
        EMPTY = new HierarchicalUri(null, part, PathPart.EMPTY, part, part);
        HEX_DIGITS = "0123456789ABCDEF".toCharArray();
    }

    private Uri() {
    }

    public static String encode(String str) {
        return encode(str, null);
    }

    public static String encode(String str, String str2) {
        StringBuilder sb = null;
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i;
            while (i2 < length && isAllowed(str.charAt(i2), str2)) {
                i2++;
            }
            if (i2 == length) {
                if (i != 0) {
                    sb.append((CharSequence) str, i, length);
                    return sb.toString();
                }
                return str;
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            if (i2 > i) {
                sb.append((CharSequence) str, i, i2);
            }
            i = i2 + 1;
            while (i < length && !isAllowed(str.charAt(i), str2)) {
                i++;
            }
            try {
                byte[] bytes = str.substring(i2, i).getBytes("UTF-8");
                int length2 = bytes.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    sb.append('%');
                    char[] cArr = HEX_DIGITS;
                    sb.append(cArr[(bytes[i3] & 240) >> 4]);
                    sb.append(cArr[bytes[i3] & Ascii.SI]);
                }
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
        if (sb != null) {
            return sb.toString();
        }
        return str;
    }

    private static boolean isAllowed(char c, String str) {
        if (c >= 'A' && c <= 'Z') {
            return true;
        }
        if (c >= 'a' && c <= 'z') {
            return true;
        }
        if ((c < '0' || c > '9') && "_-!.~'()*".indexOf(c) == -1) {
            return (str == null || str.indexOf(c) == -1) ? false : true;
        }
        return true;
    }

    public static Uri parse(String str) {
        return new StringUri(str);
    }

    public abstract Builder buildUpon();

    public int compareTo(Uri uri) {
        return toString().compareTo(uri.toString());
    }

    public boolean equals(Object obj) {
        if (obj instanceof Uri) {
            return toString().equals(((Uri) obj).toString());
        }
        return false;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public abstract String toString();
}
