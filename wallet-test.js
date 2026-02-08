import http from 'k6/http';
import { check } from 'k6';

export const options = {
  scenarios: {
    high_load: {
      executor: 'constant-arrival-rate',
      rate: 50,
      timeUnit: '1s',
      duration: '30s',
      preAllocatedVUs: 50,
      maxVUs: 100,
    },
  },
};

const walletId = "92d81c78-4c7f-4477-a5d8-7959e961ee3a";

export default function () {

  const res = http.put(
    `http://localhost:8080/wallets/${walletId}/deposit?amount=1`
  );

  check(res, {
    'status is 200': (r) => r.status === 200,
  });
}
