function countPrimes(n){ // count primes < n
    if (n <= 2) return 0;

    let primeBool = new Array(n).fill(true);

    primeBool[0] = false;
    primeBool[1] = false;
    
    for(let i = 2; i * i < n; i++){
        if(primeBool[i]){
            for(let j = i * i; j < n; j += i){
                primeBool[j] = false;
            }
        }
    }

    let count = 0;
    primeBool.forEach((val)=>{
        if(val){
            count++;
        }
    })
    return count;
}

console.log(countPrimes(10))