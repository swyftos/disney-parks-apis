package org.antlr.v4.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;
import org.antlr.v4.runtime.misc.Interval;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class UnbufferedCharStream implements CharStream {
    protected int currentCharIndex;
    protected char[] data;
    protected Reader input;
    protected int lastChar;
    protected int lastCharBufferStart;
    protected int n;
    public String name;
    protected int numMarkers;
    protected int p;

    public UnbufferedCharStream() {
        this(256);
    }

    public UnbufferedCharStream(int i) {
        this.p = 0;
        this.numMarkers = 0;
        this.lastChar = -1;
        this.currentCharIndex = 0;
        this.n = 0;
        this.data = new char[i];
    }

    public UnbufferedCharStream(InputStream inputStream) {
        this(inputStream, 256);
    }

    public UnbufferedCharStream(Reader reader) {
        this(reader, 256);
    }

    public UnbufferedCharStream(InputStream inputStream, int i) {
        this(i);
        this.input = new InputStreamReader(inputStream);
        fill(1);
    }

    public UnbufferedCharStream(Reader reader, int i) {
        this(i);
        this.input = reader;
        fill(1);
    }

    @Override // org.antlr.v4.runtime.IntStream
    public void consume() {
        if (LA(1) == -1) {
            throw new IllegalStateException("cannot consume EOF");
        }
        char[] cArr = this.data;
        int i = this.p;
        char c = cArr[i];
        this.lastChar = c;
        if (i == this.n - 1 && this.numMarkers == 0) {
            this.n = 0;
            this.p = -1;
            this.lastCharBufferStart = c;
        }
        this.p++;
        this.currentCharIndex++;
        sync(1);
    }

    protected void sync(int i) {
        int i2 = (((this.p + i) - 1) - this.n) + 1;
        if (i2 > 0) {
            fill(i2);
        }
    }

    protected int fill(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.n;
            if (i3 > 0 && this.data[i3 - 1] == 65535) {
                return i2;
            }
            try {
                add(nextChar());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return i;
    }

    protected int nextChar() throws IOException {
        return this.input.read();
    }

    protected void add(int i) {
        int i2 = this.n;
        char[] cArr = this.data;
        if (i2 >= cArr.length) {
            this.data = Arrays.copyOf(cArr, cArr.length * 2);
        }
        char[] cArr2 = this.data;
        int i3 = this.n;
        this.n = i3 + 1;
        cArr2[i3] = (char) i;
    }

    @Override // org.antlr.v4.runtime.IntStream
    public int LA(int i) {
        char c;
        if (i == -1) {
            return this.lastChar;
        }
        sync(i);
        int i2 = (this.p + i) - 1;
        if (i2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 < this.n && (c = this.data[i2]) != 65535) {
            return c;
        }
        return -1;
    }

    @Override // org.antlr.v4.runtime.IntStream
    public int mark() {
        int i = this.numMarkers;
        if (i == 0) {
            this.lastCharBufferStart = this.lastChar;
        }
        int i2 = (-i) - 1;
        this.numMarkers = i + 1;
        return i2;
    }

    @Override // org.antlr.v4.runtime.IntStream
    public void release(int i) {
        int i2;
        int i3 = this.numMarkers;
        if (i != (-i3)) {
            throw new IllegalStateException("release() called with an invalid marker.");
        }
        int i4 = i3 - 1;
        this.numMarkers = i4;
        if (i4 != 0 || (i2 = this.p) <= 0) {
            return;
        }
        char[] cArr = this.data;
        System.arraycopy(cArr, i2, cArr, 0, this.n - i2);
        this.n -= this.p;
        this.p = 0;
        this.lastCharBufferStart = this.lastChar;
    }

    @Override // org.antlr.v4.runtime.IntStream
    public int index() {
        return this.currentCharIndex;
    }

    @Override // org.antlr.v4.runtime.IntStream
    public void seek(int i) {
        int i2 = this.currentCharIndex;
        if (i == i2) {
            return;
        }
        if (i > i2) {
            sync(i - i2);
            i = Math.min(i, (getBufferStartIndex() + this.n) - 1);
        }
        int bufferStartIndex = i - getBufferStartIndex();
        if (bufferStartIndex < 0) {
            throw new IllegalArgumentException("cannot seek to negative index " + i);
        }
        if (bufferStartIndex >= this.n) {
            throw new UnsupportedOperationException("seek to index outside buffer: " + i + " not in " + getBufferStartIndex() + ".." + (getBufferStartIndex() + this.n));
        }
        this.p = bufferStartIndex;
        this.currentCharIndex = i;
        if (bufferStartIndex == 0) {
            this.lastChar = this.lastCharBufferStart;
        } else {
            this.lastChar = this.data[bufferStartIndex - 1];
        }
    }

    @Override // org.antlr.v4.runtime.IntStream
    public int size() {
        throw new UnsupportedOperationException("Unbuffered stream cannot know its size");
    }

    @Override // org.antlr.v4.runtime.IntStream
    public String getSourceName() {
        return this.name;
    }

    @Override // org.antlr.v4.runtime.CharStream
    public String getText(Interval interval) {
        if (interval.a < 0 || interval.b < interval.a - 1) {
            throw new IllegalArgumentException("invalid interval");
        }
        int bufferStartIndex = getBufferStartIndex();
        int i = this.n;
        if (i > 0 && this.data[i - 1] == 65535 && interval.a + interval.length() > this.n + bufferStartIndex) {
            throw new IllegalArgumentException("the interval extends past the end of the stream");
        }
        if (interval.a < bufferStartIndex || interval.b >= this.n + bufferStartIndex) {
            throw new UnsupportedOperationException("interval " + interval + " outside buffer: " + bufferStartIndex + ".." + ((bufferStartIndex + this.n) - 1));
        }
        return new String(this.data, interval.a - bufferStartIndex, interval.length());
    }

    protected final int getBufferStartIndex() {
        return this.currentCharIndex - this.p;
    }
}
