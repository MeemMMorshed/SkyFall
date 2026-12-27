package androidx.core.net;

/* JADX INFO: loaded from: base/dex/classes.dex */
public class ParseException extends RuntimeException {
    public final String response;

    ParseException(String str) {
        super(str);
        this.response = str;
    }
}
