package com.disney.wdpro.httpclient;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public abstract class Uri implements Comparable<Uri> {
    public static final Uri EMPTY;
    private static final char[] HEX_DIGITS;

    public abstract Builder buildUpon();

    public abstract String toString();

    static {
        Part part = Part.NULL;
        EMPTY = new HierarchicalUri(null, part, PathPart.EMPTY, part, part);
        HEX_DIGITS = "0123456789ABCDEF".toCharArray();
    }

    private Uri() {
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

    @Override // java.lang.Comparable
    public int compareTo(Uri uri) {
        return toString().compareTo(uri.toString());
    }

    public static Uri parse(String str) {
        return new StringUri(str);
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
            this.scheme = "NOT CACHED";
            if (str == null) {
                throw new NullPointerException("uriString");
            }
            this.uriString = str;
        }

        private int findSchemeSeparator() {
            if (this.cachedSsi == -2) {
                int iIndexOf = this.uriString.indexOf(58);
                this.cachedSsi = iIndexOf;
                return iIndexOf;
            }
            return this.cachedSsi;
        }

        private int findFragmentSeparator() {
            if (this.cachedFsi == -2) {
                int iIndexOf = this.uriString.indexOf(35, findSchemeSeparator());
                this.cachedFsi = iIndexOf;
                return iIndexOf;
            }
            return this.cachedFsi;
        }

        public boolean isHierarchical() {
            int iFindSchemeSeparator = findSchemeSeparator();
            if (iFindSchemeSeparator == -1) {
                return true;
            }
            int i = iFindSchemeSeparator + 1;
            return this.uriString.length() != i && this.uriString.charAt(i) == '/';
        }

        public String getScheme() {
            if (!"NOT CACHED".equals(this.scheme)) {
                return this.scheme;
            }
            String scheme = parseScheme();
            this.scheme = scheme;
            return scheme;
        }

        private String parseScheme() {
            int iFindSchemeSeparator = findSchemeSeparator();
            if (iFindSchemeSeparator == -1) {
                return null;
            }
            return this.uriString.substring(0, iFindSchemeSeparator);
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

        private String parseSsp() {
            int iFindSchemeSeparator = findSchemeSeparator();
            int iFindFragmentSeparator = findFragmentSeparator();
            if (iFindFragmentSeparator == -1) {
                return this.uriString.substring(iFindSchemeSeparator + 1);
            }
            return this.uriString.substring(iFindSchemeSeparator + 1, iFindFragmentSeparator);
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

        private PathPart getPathPart() {
            PathPart pathPart = this.path;
            if (pathPart != null) {
                return pathPart;
            }
            PathPart pathPartFromEncoded = PathPart.fromEncoded(parsePath());
            this.path = pathPartFromEncoded;
            return pathPartFromEncoded;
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

        private Part getQueryPart() {
            Part part = this.query;
            if (part != null) {
                return part;
            }
            Part partFromEncoded = Part.fromEncoded(parseQuery());
            this.query = partFromEncoded;
            return partFromEncoded;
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

        private Part getFragmentPart() {
            Part part = this.fragment;
            if (part != null) {
                return part;
            }
            Part partFromEncoded = Part.fromEncoded(parseFragment());
            this.fragment = partFromEncoded;
            return partFromEncoded;
        }

        private String parseFragment() {
            int iFindFragmentSeparator = findFragmentSeparator();
            if (iFindFragmentSeparator == -1) {
                return null;
            }
            return this.uriString.substring(iFindFragmentSeparator + 1);
        }

        @Override // com.disney.wdpro.httpclient.Uri
        public String toString() {
            return this.uriString;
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

        @Override // com.disney.wdpro.httpclient.Uri
        public Builder buildUpon() {
            if (isHierarchical()) {
                return new Builder().scheme(getScheme()).authority(getAuthorityPart()).path(getPathPart()).query(getQueryPart()).fragment(getFragmentPart());
            }
            return new Builder().scheme(getScheme()).opaquePart(getSsp()).fragment(getFragmentPart());
        }
    }

    private static class OpaqueUri extends Uri {
        private volatile String cachedString;
        private final Part fragment;
        private final String scheme;
        private final Part ssp;

        @Override // com.disney.wdpro.httpclient.Uri, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Uri uri) {
            return super.compareTo(uri);
        }

        private OpaqueUri(String str, Part part, Part part2) {
            super();
            this.cachedString = "NOT CACHED";
            this.scheme = str;
            this.ssp = part;
            this.fragment = part2 == null ? Part.NULL : part2;
        }

        public String getEncodedSchemeSpecificPart() {
            return this.ssp.getEncoded();
        }

        @Override // com.disney.wdpro.httpclient.Uri
        public String toString() {
            if (!"NOT CACHED".equals(this.scheme)) {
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

        @Override // com.disney.wdpro.httpclient.Uri
        public Builder buildUpon() {
            return new Builder().scheme(this.scheme).opaquePart(this.ssp).fragment(this.fragment);
        }
    }

    private static abstract class AbstractHierarchicalUri extends Uri {
        private volatile String host;
        private volatile int port;

        private AbstractHierarchicalUri() {
            super();
            this.host = "NOT CACHED";
            this.port = -2;
        }

        @Override // com.disney.wdpro.httpclient.Uri, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Uri uri) {
            return super.compareTo(uri);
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
            this.uriString = "NOT CACHED";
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

        @Override // com.disney.wdpro.httpclient.Uri
        public String toString() {
            if (!"NOT CACHED".equals(this.uriString)) {
                return this.uriString;
            }
            String strMakeUriString = makeUriString();
            this.uriString = strMakeUriString;
            return strMakeUriString;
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
    }

    public static final class Builder {
        private Part authority;
        private Part fragment;
        private Part opaquePart;
        private PathPart path;
        private Part query;
        private String scheme;

        public Builder scheme(String str) {
            this.scheme = str;
            return this;
        }

        Builder opaquePart(Part part) {
            this.opaquePart = part;
            return this;
        }

        Builder authority(Part part) {
            this.opaquePart = null;
            this.authority = part;
            return this;
        }

        Builder path(PathPart pathPart) {
            this.opaquePart = null;
            this.path = pathPart;
            return this;
        }

        public Builder encodedPath(String str) {
            return path(PathPart.fromEncoded(str));
        }

        public Builder appendPath(String str) {
            return path(PathPart.appendDecodedSegment(this.path, str));
        }

        public Builder appendEncodedPath(String str) {
            return path(PathPart.appendEncodedSegment(this.path, str));
        }

        Builder query(Part part) {
            this.opaquePart = null;
            this.query = part;
            return this;
        }

        Builder fragment(Part part) {
            this.fragment = part;
            return this;
        }

        public Builder appendQueryParameter(String str, String str2) {
            return appendQueryParameter(str, str2, "&");
        }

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

        public Uri build() {
            if (this.opaquePart != null) {
                if (this.scheme == null) {
                    throw new UnsupportedOperationException("An opaque URI must have a scheme.");
                }
                return new OpaqueUri(this.scheme, this.opaquePart, this.fragment);
            }
            PathPart pathPartMakeAbsolute = this.path;
            if (pathPartMakeAbsolute == null || pathPartMakeAbsolute == PathPart.NULL) {
                pathPartMakeAbsolute = PathPart.EMPTY;
            } else if (hasSchemeOrAuthority()) {
                pathPartMakeAbsolute = PathPart.makeAbsolute(pathPartMakeAbsolute);
            }
            return new HierarchicalUri(this.scheme, this.authority, pathPartMakeAbsolute, this.query, this.fragment);
        }

        private boolean hasSchemeOrAuthority() {
            if (this.scheme != null) {
                return true;
            }
            Part part = this.authority;
            return (part == null || part == Part.NULL) ? false : true;
        }

        public String toString() {
            return build().toString();
        }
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
                    sb.append(cArr[bytes[i3] & 15]);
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

    static abstract class AbstractPart {
        volatile String decoded;
        volatile String encoded;

        AbstractPart(String str, String str2) {
            this.encoded = str;
            this.decoded = str2;
        }
    }

    static class Part extends AbstractPart {
        static final Part NULL = new EmptyPart(null);
        static final Part EMPTY = new EmptyPart("");

        boolean isEmpty() {
            return false;
        }

        private Part(String str, String str2) {
            super(str, str2);
        }

        String getEncoded() {
            if (!"NOT CACHED".equals(this.encoded)) {
                return this.encoded;
            }
            String strEncode = Uri.encode(this.decoded);
            this.encoded = strEncode;
            return strEncode;
        }

        static Part nonNull(Part part) {
            return part == null ? NULL : part;
        }

        static Part fromEncoded(String str) {
            return from(str, "NOT CACHED");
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
            if (str2.length() == 0) {
                return EMPTY;
            }
            return new Part(str, str2);
        }

        private static class EmptyPart extends Part {
            @Override // com.disney.wdpro.httpclient.Uri.Part
            boolean isEmpty() {
                return true;
            }

            public EmptyPart(String str) {
                super(str, str);
            }
        }
    }

    static class PathPart extends AbstractPart {
        static final PathPart NULL = new PathPart(null, null);
        static final PathPart EMPTY = new PathPart("", "");

        private PathPart(String str, String str2) {
            super(str, str2);
        }

        String getEncoded() {
            if (!"NOT CACHED".equals(this.encoded)) {
                return this.encoded;
            }
            String strEncode = Uri.encode(this.decoded, "/");
            this.encoded = strEncode;
            return strEncode;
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

        static PathPart appendDecodedSegment(PathPart pathPart, String str) {
            return appendEncodedSegment(pathPart, Uri.encode(str));
        }

        static PathPart fromEncoded(String str) {
            return from(str, "NOT CACHED");
        }

        static PathPart from(String str, String str2) {
            if (str == null) {
                return NULL;
            }
            if (str.length() == 0) {
                return EMPTY;
            }
            return new PathPart(str, str2);
        }

        static PathPart makeAbsolute(PathPart pathPart) {
            String str;
            String str2 = "NOT CACHED";
            boolean zEquals = "NOT CACHED".equals(pathPart.encoded);
            String str3 = !zEquals ? pathPart.encoded : pathPart.decoded;
            if (str3 == null || str3.length() == 0 || str3.startsWith("/")) {
                return pathPart;
            }
            if (zEquals) {
                str = "NOT CACHED";
            } else {
                str = "/" + pathPart.encoded;
            }
            if (!"NOT CACHED".equals(pathPart.decoded)) {
                str2 = "/" + pathPart.decoded;
            }
            return new PathPart(str, str2);
        }
    }
}
