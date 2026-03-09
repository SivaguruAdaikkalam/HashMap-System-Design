import java.util.*;

class TokenBucket{

    int tokens;
    long lastRefill;

    TokenBucket(int tokens){

        this.tokens = tokens;
        this.lastRefill = System.currentTimeMillis();
    }
}

public class RateLimiter {

    HashMap<String,TokenBucket> clients = new HashMap<>();

    public boolean checkLimit(String clientId){

        clients.putIfAbsent(clientId,new TokenBucket(1000));

        TokenBucket bucket = clients.get(clientId);

        if(bucket.tokens > 0){

            bucket.tokens--;
            return true;
        }

        return false;
    }

    public static void main(String[] args){

        RateLimiter rl = new RateLimiter();

        System.out.println(rl.checkLimit("client1"));
    }
}