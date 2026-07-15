function gcd(a,b){
    if(b==0) return a;

    return gcd(b, a%b)
}

function minOperations(arr){
    if(arr==null || arr.length==0) return 0;
    if(arr.length == 1) return arr[0];

    let currentGCD = arr[0]

    for(let i = 1; i < arr.length; i++){
        currentGCD = gcd(currentGCD, arr[i])

        if(currentGCD==1) break;
    }

    return currentGCD;
}

let arr = [6, 9, 12];
console.log(minOperations(arr));